package com.acme.hello.platform.eb7793u20241a195.storage.infrastructure.persistence.jpa.assemblers;

import com.acme.hello.platform.eb7793u20241a195.storage.domain.model.aggregates.StorageBooking;
import com.acme.hello.platform.eb7793u20241a195.storage.domain.model.valueobjects.CustomerCode;
import com.acme.hello.platform.eb7793u20241a195.storage.domain.model.valueobjects.StorageCapacity;
import com.acme.hello.platform.eb7793u20241a195.storage.infrastructure.persistence.jpa.embeddables.StorageCapacityEmbeddable;
import com.acme.hello.platform.eb7793u20241a195.storage.infrastructure.persistence.jpa.entities.StorageBookingPersistenceEntity;

public final class StorageBookingPersistenceAssembler {

    private StorageBookingPersistenceAssembler() {
    }

    public static StorageBooking toDomainFromPersistence(StorageBookingPersistenceEntity entity) {
        if (entity == null) return null;
        var requested = entity.getRequestedCapacity();
        return StorageBooking.reconstitute(
                entity.getId(),
                entity.getRoomId(),
                new CustomerCode(entity.getCustomerCode()),
                new StorageCapacity(requested.getAmount(), requested.getUnit()),
                entity.getBookingStatus(),
                entity.getRequestedAt());
    }

    public static StorageBookingPersistenceEntity toPersistenceFromDomain(StorageBooking booking) {
        if (booking == null) return null;
        var entity = new StorageBookingPersistenceEntity();
        if (booking.getId() != null) {
            entity.setId(booking.getId());
        }
        entity.setRoomId(booking.getRoomId());
        entity.setCustomerCode(booking.getCustomerCode().value());
        var capacity = booking.getRequestedCapacity();
        entity.setRequestedCapacity(new StorageCapacityEmbeddable(capacity.amount(), capacity.unit()));
        entity.setBookingStatus(booking.getBookingStatus());
        entity.setRequestedAt(booking.getRequestedAt());
        return entity;
    }
}
