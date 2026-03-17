package org.alvant.socialmediaserver;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = {"org.alvant.openapi"})
public class SocialmediaserverApplication {

    public static void main(String[] args) {
        SpringApplication.run(SocialmediaserverApplication.class, args);
    }

}
