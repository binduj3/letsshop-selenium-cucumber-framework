package io.github.binduj3.letsshop.models;

public record RegistrationData(String firstName, String lastName, String phone,
                               String occupation, String gender, String password) { }