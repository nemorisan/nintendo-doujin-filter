package com.nintendodoujinfilter;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
/**
 * Spring Bootアプリケーション起動クラス
 */
@SpringBootApplication
public class NintendoDoujinFilterApplication {

    public static void main(String[] args) {
        SpringApplication.run(
                NintendoDoujinFilterApplication.class,
                args
        );
    }
}
