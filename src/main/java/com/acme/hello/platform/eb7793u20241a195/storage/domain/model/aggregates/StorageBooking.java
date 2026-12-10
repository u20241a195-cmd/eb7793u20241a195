package com.acme.hello.platform.eb7793u20241a195.storage.domain.model.aggregates;

import com.acme.hello.platform.eb7793u20241a195.shared.domain.model.aggregates.AbstractDomainAggregateRoot;
import com.acme.hello.platform.eb7793u20241a195.storage.domain.model.events.StorageBookingCreatedEvent;
import com.acme.hello.platform.eb7793u20241a195.storage.domain.model.valueobjects.BookingStatus;
import com.acme.hello.platform.eb7793u20241a195.storage.domain.model.valueobjects.CustomerCode;
import com.acme.hello.platform.eb7793u20241a195.storage.domain.model.valueobjects.StorageCapacity;
import lombok.Getter;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Objects;

@Getter
public class StorageBooking extends AbstractDomainAggregateRoot<StorageBooking> {
    public static final ZoneId LIMA_ZONE = ZoneId.of("America/Lima");

    private Long id;

    private Long roomId;

    private CustomerCode customerCode;

    private StorageCapacity requestedCapacity;

    private BookingStatus bookingStatus;

    private LocalDateTime requestedAt;

    public StorageBooking(Long roomId, CustomerCode customerCode, StorageCapacity requestedCapacity, LocalDateTime requestedAt) {
        if (roomId == null || roomId < 1) {
            throw new IllegalArgumentException("Room id cannot be null or less than 1");
        }
        this.customerCode = Objects.requireNonNull(customerCode, "customerCode is required");
        Objects.requireNonNull(requestedCapacity, "requestedCapacity is required");
        if (!requestedCapacity.isPositive()) {
            throw new IllegalArgumentException("Requested capacity amount must be greater than 0.00");
        }
        Objects.requireNonNull(requestedAt, "requestedAt is required");
        if (requestedAt.isAfter(LocalDateTime.now(LIMA_ZONE))) {
            throw new IllegalArgumentException("Requested at cannot be after the current date and time");
        }
        this.roomId = roomId;
        this.requestedCapacity = requestedCapacity;
        this.requestedAt = requestedAt;
        this.bookingStatus = BookingStatus.PENDING;
    }

    public static StorageBooking reconstitute(
            Long id,
            Long roomId,
            CustomerCode customerCode,
            StorageCapacity requestedCapacity,
            BookingStatus bookingStatus,
            LocalDateTime requestedAt) {
        var booking = new StorageBooking(roomId, customerCode, requestedCapacity, requestedAt);
        booking.id = id;
        booking.bookingStatus = Objects.requireNonNull(bookingStatus, "bookingStatus is required");
        return booking;
    }

    public void registerCreatedEvent() {
        if (this.id == null) {
            throw new IllegalStateException("Storage booking id must be generated before publishing the created event");
        }
        this.registerDomainEvent(new StorageBookingCreatedEvent(this, this.roomId, this.id, this.requestedCapacity, this.requestedAt));
    }
}
