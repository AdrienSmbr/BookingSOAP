package org.tp.soap.translationserver;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = {
        "org.tp.soap.agencyserver.controller",
        "org.tp.soap.agencyserver.service",
        "org.tp.soap.agencyserver.client"
})
public class TranslationServerApplication {

    public static void main(String[] args) {
        SpringApplication.run(TranslationServerApplication.class, args);
    }

}
