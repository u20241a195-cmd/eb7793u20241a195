package com.acme.hello.platform.eb7793u20241a195.storage.domain.model.events;

import com.acme.hello.platform.eb7793u20241a195.storage.domain.model.valueobjects.StorageCapacity;
import lombok.Getter;
import org.springframework.context.ApplicationEvent;

import java.time.LocalDateTime;

@Getter
public class StorageBookingCreatedEvent extends ApplicationEvent {
    private final Long roomId;

    private final Long bookingId;

    private final StorageCapacity requestedCapacity;

    private final LocalDateTime requestedAt;

    public StorageBookingCreatedEvent(Object source, Long roomId, Long bookingId, StorageCapacity requestedCapacity, LocalDateTime requestedAt) {
        super(source);
        this.roomId = roomId;
        this.bookingId = bookingId;
        this.requestedCapacity = requestedCapacity;
        this.requestedAt = requestedAt;
    }
}
