package com.asir.urlshortener.service;

import com.asir.urlshortener.model.ShortUrl;
import com.asir.urlshortener.repository.ShortUrlRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.security.SecureRandom;
import java.util.Optional;
import java.util.Random;
import java.util.UUID;

@Service
public class UrlService {

    private final ShortUrlRepository repository;
    private final Random random = new SecureRandom();
    private static final String ALPHABET = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";

    public UrlService(ShortUrlRepository repository) {
        this.repository = repository;
    }

    private String generateCode(int length) {
        StringBuilder sb = new StringBuilder(length);
        for (int i = 0; i < length; i++) {
            sb.append(ALPHABET.charAt(random.nextInt(ALPHABET.length())));
        }
        return sb.toString();
    }

    private String generateUniqueCode() {
        for (int i = 0; i < 10; i++) {
            String code = generateCode(6);
            if (repository.findByShortCode(code) == null) return code;
        }
        return UUID.randomUUID().toString().substring(0, 8);
    }

    public ShortUrl createShortUrl(String originalUrl) {
        // basic normalization: trim
        String url = originalUrl == null ? "" : originalUrl.trim();
        String code = generateUniqueCode();
        ShortUrl s = new ShortUrl(url, code);
        return repository.save(s);
    }

    @Transactional
    public Optional<ShortUrl> getByShortCode(String shortCode) {
        ShortUrl s = repository.findByShortCode(shortCode);
        if (s != null) {
            s.setClickCount(s.getClickCount() + 1);
            repository.save(s);
            return Optional.of(s);
        }
        return Optional.empty();
    }
}