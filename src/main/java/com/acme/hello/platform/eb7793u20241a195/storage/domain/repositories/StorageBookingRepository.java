package com.acme.hello.platform.eb7793u20241a195.storage.domain.repositories;

import com.acme.hello.platform.eb7793u20241a195.storage.domain.model.aggregates.StorageBooking;

import java.util.Optional;

public interface StorageBookingRepository {
    Optional<StorageBooking> findById(Long id);

    StorageBooking save(StorageBooking storageBooking);
}
