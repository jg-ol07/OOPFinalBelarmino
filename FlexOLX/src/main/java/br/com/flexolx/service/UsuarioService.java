package br.com.flexolx.service;

import br.com.flexolx.dto.request.AdicionarPerfilRequestDTO;
import br.com.flexolx.dto.request.AlterarSenhaRequestDTO;
import br.com.flexolx.dto.request.CadastroUsuarioRequestDTO;
import br.com.flexolx.dto.request.LoginRequestDTO;
import br.com.flexolx.exception.RecursoNaoEncontradoException;
import br.com.flexolx.model.enums.StatusAnuncio;
import br.com.flexolx.model.enums.TipoUsuario;
import br.com.flexolx.model.usuario.PerfilAdministrador;
import br.com.flexolx.model.usuario.PerfilAvaliador;
import br.com.flexolx.model.usuario.PerfilCliente;
import br.com.flexolx.model.usuario.PerfilCorretor;
import br.com.flexolx.model.usuario.PerfilImobiliaria;
import br.com.flexolx.model.usuario.PerfilProprietarioDireto;
import br.com.flexolx.model.usuario.PerfilUsuario;
import br.com.flexolx.model.usuario.Usuario;
import br.com.flexolx.repository.ImovelRepository;
import br.com.flexolx.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Orquestra os casos de uso relacionados a usuarios, delegando as regras de
 * negocio para os metodos ja existentes na classe {@link Usuario} do dominio.
 */
@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final ImovelRepository imovelRepository;

    public UsuarioService(UsuarioRepository usuarioRepository, ImovelRepository imovelRepository) {
        this.usuarioRepository = usuarioRepository;
        this.imovelRepository = imovelRepository;
    }

    public Usuario cadastrar(CadastroUsuarioRequestDTO dto) {
        if (dto.tipoPerfilInicial() == TipoUsuario.ADMINISTRADOR) {
            throw new IllegalArgumentException(
                    "O perfil de Administrador nao pode ser criado atraves do cadastro publico."
            );
        }

        if (usuarioRepository.existePorEmail(dto.email())) {
            throw new IllegalArgumentException("Ja existe um usuario cadastrado com este e-mail.");
        }

        PerfilUsuario perfilInicial = criarPerfil(dto.tipoPerfilInicial(), dto.registroProfissional());

        Usuario usuario = new Usuario(
                dto.nome(), dto.email(), dto.senha(), dto.telefone(), perfilInicial
        );

        return usuarioRepository.salvar(usuario);
    }

    public Usuario autenticar(LoginRequestDTO dto) {
        Usuario usuario = usuarioRepository.buscarPorEmail(dto.email())
                .orElseThrow(() -> new IllegalArgumentException("E-mail ou senha invalidos."));

        if (!usuario.autenticar(dto.email(), dto.senha())) {
            throw new IllegalArgumentException("E-mail ou senha invalidos.");
        }

        return usuario;
    }

    public Usuario buscarPorId(String id) {
        return usuarioRepository.buscarPorId(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Usuario nao encontrado: " + id));
    }

    public List<Usuario> listarTodos() {
        return usuarioRepository.listarTodos();
    }

    public void alterarSenha(String usuarioId, AlterarSenhaRequestDTO dto) {
        Usuario usuario = buscarPorId(usuarioId);
        usuario.alterarSenha(dto.senhaAntiga(), dto.novaSenha());
    }

    public Usuario adicionarPerfil(String usuarioId, AdicionarPerfilRequestDTO dto) {
        Usuario usuario = buscarPorId(usuarioId);
        PerfilUsuario perfil = criarPerfil(dto.tipo(), dto.registroProfissional());
        usuario.adicionarPerfil(perfil);
        return usuario;
    }

    /**
     * Remove um perfil do usuario, bloqueando a operacao caso existam anuncios
     * ainda nao finalizados vinculados a ele (validacao de dependencia).
     */
    public Usuario removerPerfil(String usuarioId, TipoUsuario tipo) {
        Usuario usuario = buscarPorId(usuarioId);

        usuario.removerPerfil(tipo, (id, tipoRemovido) -> {
            boolean possuiAnuncioEmAndamento = imovelRepository.listarPorVendedor(id).stream()
                    .anyMatch(imovel -> imovel.getStatus() != StatusAnuncio.VENDIDO
                            && imovel.getStatus() != StatusAnuncio.ALUGADO
                            && imovel.getStatus() != StatusAnuncio.ENCERRADO);

            if (possuiAnuncioEmAndamento) {
                throw new IllegalStateException(
                        "Nao e possivel remover o perfil: existem anuncios em andamento vinculados a ele."
                );
            }
        });

        return usuario;
    }

    private PerfilUsuario criarPerfil(TipoUsuario tipo, String registro) {
        return switch (tipo) {
            case CLIENTE -> new PerfilCliente();
            case PROPRIETARIO_DIRETO -> new PerfilProprietarioDireto();
            case IMOBILIARIA -> new PerfilImobiliaria(registro);
            case CORRETOR -> new PerfilCorretor(registro);
            case AVALIADOR -> new PerfilAvaliador(registro);
            case ADMINISTRADOR -> new PerfilAdministrador();
        };
    }
}
