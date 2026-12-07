package io.github.binduj3.letsshop.api.models;

public record LoginResponse(String token, String userId, String message) { }