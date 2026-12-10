package com.acme.hello.platform.eb7793u20241a195.storage.infrastructure.persistence.jpa.entities;

import com.acme.hello.platform.eb7793u20241a195.shared.infrastructure.persistence.jpa.entities.AuditableAbstractPersistenceEntity;
import com.acme.hello.platform.eb7793u20241a195.storage.infrastructure.persistence.jpa.embeddables.StorageCapacityEmbeddable;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "cold_rooms")
@Getter
@Setter
@NoArgsConstructor
public class ColdRoomPersistenceEntity extends AuditableAbstractPersistenceEntity {

    @Column(name = "room_code", nullable = false, unique = true, length = 9)
    private String roomCode;

    @Column(name = "location_code", nullable = false)
    private String locationCode;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "amount", column = @Column(name = "available_amount", nullable = false, precision = 15, scale = 2)),
            @AttributeOverride(name = "unit", column = @Column(name = "available_unit", nullable = false, length = 3))
    })
    private StorageCapacityEmbeddable availableCapacity;

    @Column(name = "active_booking_id")
    private Long activeBookingId;

    @Version
    @Column(name = "version", nullable = false)
    private Long version;
}
