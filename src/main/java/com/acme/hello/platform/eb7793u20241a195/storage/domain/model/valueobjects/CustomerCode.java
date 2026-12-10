package com.acme.hello.platform.eb7793u20241a195.storage.domain.model.valueobjects;

import org.jspecify.annotations.NullMarked;

import java.util.regex.Pattern;

@NullMarked
public record CustomerCode(String value) {
    private static final Pattern CUSTOMER_CODE_PATTERN = Pattern.compile("^[A-Z]{3}\\d{3}$");

    public CustomerCode {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("Customer code cannot be null or blank");
        }
        if (!CUSTOMER_CODE_PATTERN.matcher(value).matches()) {
            throw new IllegalArgumentException("Customer code must have 3 uppercase letters followed by 3 digits");
        }
    }
}
