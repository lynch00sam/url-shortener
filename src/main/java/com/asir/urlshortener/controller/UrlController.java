package com.asir.urlshortener.controller;

import com.asir.urlshortener.model.ShortUrl;
import com.asir.urlshortener.service.UrlService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.view.RedirectView;

import java.util.Optional;

@Controller
public class UrlController {

    private final UrlService urlService;
    public UrlController(UrlService urlService) { this.urlService = urlService; }

    // show form
    @GetMapping("/")
    public String home() {
        return "index";
    }

    // handle form submit (POST)
    @PostMapping("/shorten")
    public String shortenUrl(@RequestParam("url") String url, Model model) {
        ShortUrl s = urlService.createShortUrl(url);
        String shortLink = "http://localhost:8080/" + s.getShortCode();
        model.addAttribute("originalUrl", s.getOriginalUrl());
        model.addAttribute("shortUrl", shortLink);
        return "result";
    }

    // redirect by code
    @GetMapping("/{code}")
    public RedirectView redirect(@PathVariable("code") String code) {
        Optional<ShortUrl> maybe = urlService.getByShortCode(code);
        if (maybe.isPresent()) {
            String original = maybe.get().getOriginalUrl();
            if (!original.startsWith("http://") && !original.startsWith("https://")) {
                original = "https://" + original;
            }
            return new RedirectView(original);
        } else {
            return new RedirectView("/not-found");
        }
    }

    // not found page
    @GetMapping("/not-found")
    public String notFound() {
        return "notfound";
    }
}