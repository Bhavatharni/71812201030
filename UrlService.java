package com.example.urlshortener.service;

import com.example.urlshortener.dto.UrlRequest;
import com.example.urlshortener.dto.UrlResponse;
import com.example.urlshortener.entity.Url;
import com.example.urlshortener.exception.UrlNotFoundException;
import com.example.urlshortener.repo.UrlRepository;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Optional;
import java.util.UUID;

@Service
public class UrlService {

    private final UrlRepository repo;

    public UrlService(UrlRepository repo) {
        this.repo = repo;
    }

    public UrlResponse createShortUrl(UrlRequest request, String baseUrl) {
        String shortCode = (request.getShortcode() != null && !request.getShortcode().isBlank())
                ? request.getShortcode()
                : UUID.randomUUID().toString().substring(0, 6);

        // Default validity = 30 mins
        int validity = (request.getValidity() != null) ? request.getValidity() : 30;
        Instant expiry = Instant.now().plusSeconds(validity * 60L);

        Url url = new Url();
        url.setOriginalUrl(request.getUrl());
        url.setShortCode(shortCode);
        url.setExpiryDate(expiry);
        repo.save(url);

        return new UrlResponse(baseUrl + "/" + shortCode, expiry);
    }

    public String getOriginalUrl(String shortCode) {
        Url url = repo.findByShortCode(shortCode)
                .orElseThrow(() -> new UrlNotFoundException("Shortcode " + shortCode + " not found"));

        if (Instant.now().isAfter(url.getExpiryDate())) {
            throw new UrlNotFoundException("Short URL expired for shortcode: " + shortCode);
        }

        return url.getOriginalUrl();
    }
}
