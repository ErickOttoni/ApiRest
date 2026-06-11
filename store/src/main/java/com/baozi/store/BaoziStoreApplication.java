package com.baozi.store;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Classe principal da aplicação Baozi Store.
 *
 * A anotação @SpringBootApplication combina três anotações:
 *   - @Configuration: marca a classe como fonte de definições de beans
 *   - @EnableAutoConfiguration: habilita a configuração automática do Spring Boot
 *   - @ComponentScan: escaneia os componentes do pacote atual e sub-pacotes
 */
@SpringBootApplication
public class BaoziStoreApplication {

    public static void main(String[] args) {
        SpringApplication.run(BaoziStoreApplication.class, args);
    }
}
