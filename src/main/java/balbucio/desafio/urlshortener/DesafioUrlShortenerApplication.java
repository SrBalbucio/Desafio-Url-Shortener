package balbucio.desafio.urlshortener;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableScheduling
@SpringBootApplication
public class DesafioUrlShortenerApplication {

    public static void main(String[] args) {
        SpringApplication.run(DesafioUrlShortenerApplication.class, args);
    }

}
