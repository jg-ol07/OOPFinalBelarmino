package br.com.flexolx;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication // ao usar esse comando, mandamos o spring boot ler todas as @Service, @Repository, @RestController
public class FlexOlxApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(FlexOlxApiApplication.class, args);
    }
}