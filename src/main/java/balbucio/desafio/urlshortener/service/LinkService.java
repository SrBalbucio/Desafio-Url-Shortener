package balbucio.desafio.urlshortener.service;

import balbucio.desafio.urlshortener.dto.RequestShorten;
import balbucio.desafio.urlshortener.entities.ShortenedLink;
import balbucio.desafio.urlshortener.repository.ShortenedLinkRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

@Service
public class LinkService {

    @Autowired
    private ShortenedLinkRepository shortenedLinkRepository;

    public ShortenedLink createNewLink(RequestShorten request) {
        ShortenedLink shortenedLink = new ShortenedLink(request.getUrl());
        shortenedLinkRepository.saveAndFlush(shortenedLink);
        return shortenedLink;
    }

    @Cacheable(value = "links_cache", key = "code")
    public ShortenedLink getByCode(String code) {
        return shortenedLinkRepository.findByCode(code);
    }

    @Scheduled(fixedRate = 60000 * 60)
    public void reportCurrentTime() {
        shortenedLinkRepository.deleteAllExpired();
    }

}
