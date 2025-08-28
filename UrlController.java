package com.example.urlshortener.controller;

import com.example.urlshortener.dto.UrlRequest;
import com.example.urlshortener.dto.UrlResponse;
import com.example.urlshortener.service.UrlService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpServletRequest;

@RestController
public class UrlController {

    private final UrlService service;

    public UrlController(UrlService service) {
        this.service = service;
    }

    @PostMapping("/shorturls")
    public ResponseEntity<UrlResponse> createShortUrl(@RequestBody UrlRequest request, HttpServletRequest httpReq) {
        String baseUrl = httpReq.getRequestURL().toString().replace(httpReq.getRequestURI(), httpReq.getContextPath());
        UrlResponse response = service.createShortUrl(request, baseUrl);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/{shortcode}")
    public ResponseEntity<Void> redirect(@PathVariable String shortcode) {
        String original = service.getOriginalUrl(shortcode);
        return ResponseEntity.status(HttpStatus.FOUND).header("Location", original).build();
    }
}
