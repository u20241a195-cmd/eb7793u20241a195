package com.acme.hello.platform.eb7793u20241a195.storage.domain.model.valueobjects;

import org.jspecify.annotations.NullMarked;

import java.util.regex.Pattern;

@NullMarked
public record RoomCode(String value) {
    private static final Pattern ROOM_CODE_PATTERN = Pattern.compile("^CC-\\d{6}$");

    public RoomCode {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("Room code cannot be null or blank");
        }
        if (!ROOM_CODE_PATTERN.matcher(value).matches()) {
            throw new IllegalArgumentException("Room code must follow the format CC-XXXXXX");
        }
    }
}
