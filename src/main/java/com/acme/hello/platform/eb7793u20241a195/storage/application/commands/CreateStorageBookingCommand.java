package com.acme.hello.platform.eb7793u20241a195.storage.application.commands;

import com.acme.hello.platform.eb7793u20241a195.storage.domain.model.valueobjects.CustomerCode;
import com.acme.hello.platform.eb7793u20241a195.storage.domain.model.valueobjects.StorageCapacity;

import java.time.LocalDateTime;

public record CreateStorageBookingCommand(Long roomId, CustomerCode customerCode, StorageCapacity requestedCapacity, LocalDateTime requestedAt) {
    public CreateStorageBookingCommand {
        if (roomId == null || roomId <= 0) {
            throw new IllegalArgumentException("roomId cannot be null or less than 1");
        }
        if (customerCode == null) {
            throw new IllegalArgumentException("customerCode cannot be null");
        }
        if (requestedCapacity == null) {
            throw new IllegalArgumentException("requestedCapacity cannot be null");
        }
        if (!requestedCapacity.isPositive()) {
            throw new IllegalArgumentException("requestedCapacity amount must be greater than 0.00");
        }
        if (requestedAt == null) {
            throw new IllegalArgumentException("requestedAt cannot be null");
        }
    }
}
