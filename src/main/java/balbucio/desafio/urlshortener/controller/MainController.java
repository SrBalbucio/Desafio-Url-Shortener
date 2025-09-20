package balbucio.desafio.urlshortener.controller;

import balbucio.desafio.urlshortener.dto.RequestShorten;
import balbucio.desafio.urlshortener.entities.ShortenedLink;
import balbucio.desafio.urlshortener.service.LinkService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.view.RedirectView;

@RestController
public class MainController {

    @Autowired
    private LinkService linkService;

    @PostMapping(value = "/shorten-url", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ShortenedLink> shortenUrl(@RequestBody @Valid RequestShorten dto) {
        return ResponseEntity.ok(linkService.createNewLink(dto));
    }

    @GetMapping("/{urlCode}")
    public ResponseEntity<Void> redirectUrl(@PathVariable("urlCode") @NotBlank @NotNull String urlCode) {
        ShortenedLink shortenedLink = linkService.getByCode(urlCode);
        if (shortenedLink == null) return ResponseEntity.notFound().build();
        HttpHeaders headers = new HttpHeaders();
        headers.add("Location", shortenedLink.getUrl());
        return new ResponseEntity<>(headers, HttpStatus.FOUND);
    }
}
