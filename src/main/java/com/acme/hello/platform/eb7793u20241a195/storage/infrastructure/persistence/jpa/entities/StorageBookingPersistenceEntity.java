package com.acme.hello.platform.eb7793u20241a195.storage.infrastructure.persistence.jpa.entities;

import com.acme.hello.platform.eb7793u20241a195.shared.infrastructure.persistence.jpa.entities.AuditableAbstractPersistenceEntity;
import com.acme.hello.platform.eb7793u20241a195.storage.domain.model.valueobjects.BookingStatus;
import com.acme.hello.platform.eb7793u20241a195.storage.infrastructure.persistence.jpa.embeddables.StorageCapacityEmbeddable;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "storage_bookings")
@Getter
@Setter
@NoArgsConstructor
public class StorageBookingPersistenceEntity extends AuditableAbstractPersistenceEntity {

    @Column(name = "room_id", nullable = false)
    private Long roomId;

    @Column(name = "customer_code", nullable = false, length = 6)
    private String customerCode;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "amount", column = @Column(name = "requested_amount", nullable = false, precision = 15, scale = 2)),
            @AttributeOverride(name = "unit", column = @Column(name = "requested_unit", nullable = false, length = 3))
    })
    private StorageCapacityEmbeddable requestedCapacity;

    @Enumerated(EnumType.STRING)
    @Column(name = "booking_status", nullable = false, length = 20)
    private BookingStatus bookingStatus;

    @Column(name = "requested_at", nullable = false)
    private LocalDateTime requestedAt;
}
