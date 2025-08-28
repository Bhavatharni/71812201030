package com.example.urlshortener.dto;

import java.time.Instant;

public class UrlResponse {
    private String shortLink;
    private Instant expiry;

    public UrlResponse(String shortLink, Instant expiry) {
        this.shortLink = shortLink;
        this.expiry = expiry;
    }

    public String getShortLink() { return shortLink; }
    public Instant getExpiry() { return expiry; }
}
