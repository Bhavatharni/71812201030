package com.example.urlshortener.dto;

public class UrlRequest {
    private String url;
    private Integer validity; // in minutes
    private String shortcode;

    public String getUrl() { return url; }
    public void setUrl(String url) { this.url = url; }

    public Integer getValidity() { return validity; }
    public void setValidity(Integer validity) { this.validity = validity; }

    public String getShortcode() { return shortcode; }
    public void setShortcode(String shortcode) { this.shortcode = shortcode; }
}
