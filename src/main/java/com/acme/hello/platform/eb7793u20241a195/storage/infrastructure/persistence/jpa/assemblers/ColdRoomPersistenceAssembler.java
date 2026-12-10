package com.acme.hello.platform.eb7793u20241a195.storage.infrastructure.persistence.jpa.assemblers;

import com.acme.hello.platform.eb7793u20241a195.storage.domain.model.aggregates.ColdRoom;
import com.acme.hello.platform.eb7793u20241a195.storage.domain.model.valueobjects.RoomCode;
import com.acme.hello.platform.eb7793u20241a195.storage.domain.model.valueobjects.StorageCapacity;
import com.acme.hello.platform.eb7793u20241a195.storage.infrastructure.persistence.jpa.embeddables.StorageCapacityEmbeddable;
import com.acme.hello.platform.eb7793u20241a195.storage.infrastructure.persistence.jpa.entities.ColdRoomPersistenceEntity;

public final class ColdRoomPersistenceAssembler {

    private ColdRoomPersistenceAssembler() {
    }

    public static ColdRoom toDomainFromPersistence(ColdRoomPersistenceEntity entity) {
        if (entity == null) return null;
        var capacity = entity.getAvailableCapacity();
        return ColdRoom.reconstitute(
                entity.getId(),
                new RoomCode(entity.getRoomCode()),
                entity.getLocationCode(),
                new StorageCapacity(capacity.getAmount(), capacity.getUnit()),
                entity.getActiveBookingId(),
                entity.getVersion());
    }

    public static ColdRoomPersistenceEntity toPersistenceFromDomain(ColdRoom coldRoom) {
        if (coldRoom == null) return null;
        var entity = new ColdRoomPersistenceEntity();
        if (coldRoom.getId() != null) {
            entity.setId(coldRoom.getId());
        }
        entity.setRoomCode(coldRoom.getRoomCode().value());
        entity.setLocationCode(coldRoom.getLocationCode());
        var available = coldRoom.getAvailableCapacity();
        entity.setAvailableCapacity(new StorageCapacityEmbeddable(available.amount(), available.unit()));
        entity.setActiveBookingId(coldRoom.getActiveBookingId());
        entity.setVersion(coldRoom.getVersion());
        return entity;
    }
}
