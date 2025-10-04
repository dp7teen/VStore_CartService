package com.dp.vstore_cartservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@EnableJpaAuditing
@SpringBootApplication
public class VStoreCartServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(VStoreCartServiceApplication.class, args);
    }

}
