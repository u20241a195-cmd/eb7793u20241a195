package com.acme.hello.platform.eb7793u20241a195.storage.interfaces.rest.transform;

import com.acme.hello.platform.eb7793u20241a195.storage.domain.model.aggregates.ColdRoom;
import com.acme.hello.platform.eb7793u20241a195.storage.interfaces.rest.resources.ColdRoomResource;

public class ColdRoomResourceFromEntityAssembler {
    public static ColdRoomResource toResourceFromEntity(ColdRoom entity) {
        return new ColdRoomResource(
                entity.getId(),
                entity.getRoomCode().value(),
                entity.getLocationCode(),
                StorageCapacityResourceFromValueObjectAssembler.toResourceFromValueObject(entity.getAvailableCapacity()),
                entity.getActiveBookingId(),
                entity.getRoomStatus().name());
    }
}
