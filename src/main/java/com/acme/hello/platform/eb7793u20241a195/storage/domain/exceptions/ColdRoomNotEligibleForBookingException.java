package com.acme.hello.platform.eb7793u20241a195.storage.domain.exceptions;



public class ColdRoomNotEligibleForBookingException extends RuntimeException {
    public ColdRoomNotEligibleForBookingException(Long coldRoomId) {
        super("Cold room with ID %s is not eligible for booking".formatted(coldRoomId));

    }

}