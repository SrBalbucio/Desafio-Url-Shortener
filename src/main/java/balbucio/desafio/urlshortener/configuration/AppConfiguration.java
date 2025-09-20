package balbucio.desafio.urlshortener.configuration;

import balbucio.desafio.urlshortener.service.LinkService;
import org.springframework.context.annotation.Bean;

public class AppConfiguration {

    @Bean
    public LinkService linkService() {
        return new LinkService();
    }
}
