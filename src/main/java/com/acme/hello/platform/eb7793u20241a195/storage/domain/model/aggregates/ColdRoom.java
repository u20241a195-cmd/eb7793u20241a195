package com.acme.hello.platform.eb7793u20241a195.storage.domain.model.aggregates;

import com.acme.hello.platform.eb7793u20241a195.shared.domain.model.aggregates.AbstractDomainAggregateRoot;
import com.acme.hello.platform.eb7793u20241a195.storage.domain.exceptions.ColdRoomNotEligibleForBookingException;
import com.acme.hello.platform.eb7793u20241a195.storage.domain.model.valueobjects.RoomCode;
import com.acme.hello.platform.eb7793u20241a195.storage.domain.model.valueobjects.RoomStatus;
import com.acme.hello.platform.eb7793u20241a195.storage.domain.model.valueobjects.StorageCapacity;
import lombok.Getter;

import java.util.Objects;

@Getter
public class ColdRoom extends AbstractDomainAggregateRoot<ColdRoom> {
    private Long id;

    private RoomCode roomCode;

    private String locationCode;

    private StorageCapacity availableCapacity;

    private Long activeBookingId;

    private Long version;

    public ColdRoom(RoomCode roomCode, String locationCode, StorageCapacity availableCapacity) {
        this.roomCode = Objects.requireNonNull(roomCode, "roomCode is required");
        if (locationCode == null || locationCode.isBlank()) {
            throw new IllegalArgumentException("Location code cannot be null or blank");
        }
        this.locationCode = locationCode;
        this.availableCapacity = Objects.requireNonNull(availableCapacity, "availableCapacity is required");
        this.activeBookingId = null;
    }

    public static ColdRoom reconstitute(
            Long id,
            RoomCode roomCode,
            String locationCode,
            StorageCapacity availableCapacity,
            Long activeBookingId,
            Long version) {
        var room = new ColdRoom(roomCode, locationCode, availableCapacity);
        room.id = id;
        room.activeBookingId = activeBookingId;
        room.version = version;
        return room;
    }

    public RoomStatus getRoomStatus() {
        return availableCapacity.isPositive() && activeBookingId == null
                ? RoomStatus.AVAILABLE
                : RoomStatus.UNAVAILABLE;
    }

    public boolean isEligibleForBooking() {
        return getRoomStatus() == RoomStatus.AVAILABLE;
    }

    public boolean hasProcessedBooking(Long bookingId) {
        return bookingId != null && bookingId.equals(this.activeBookingId);
    }

    public boolean operatesInSameUnitAs(StorageCapacity requested) {
        return availableCapacity.hasSameUnitAs(requested);
    }

    public boolean canAccommodate(StorageCapacity requested) {
        return operatesInSameUnitAs(requested) && !requested.isGreaterThan(availableCapacity);
    }

    public void subtractCapacity(StorageCapacity requested) {
        if (!isEligibleForBooking()) {
            throw new ColdRoomNotEligibleForBookingException(this.id);
        }
        this.availableCapacity = this.availableCapacity.subtract(requested);
    }

    public void assignActiveBooking(Long bookingId) {
        if (bookingId == null || bookingId < 1) {
            throw new IllegalArgumentException("Booking id cannot be null or less than 1");
        }
        if (this.activeBookingId != null) {
            throw new ColdRoomNotEligibleForBookingException(this.id);
        }
        this.activeBookingId = bookingId;
    }
}
