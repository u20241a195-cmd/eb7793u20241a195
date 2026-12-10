package com.acme.hello.platform.eb7793u20241a195.storage.infrastructure.persistence.jpa.adapters;

import com.acme.hello.platform.eb7793u20241a195.storage.domain.model.aggregates.StorageBooking;
import com.acme.hello.platform.eb7793u20241a195.storage.domain.repositories.StorageBookingRepository;
import com.acme.hello.platform.eb7793u20241a195.storage.infrastructure.persistence.jpa.assemblers.StorageBookingPersistenceAssembler;
import com.acme.hello.platform.eb7793u20241a195.storage.infrastructure.persistence.jpa.repositories.StorageBookingPersistenceRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class StorageBookingRepositoryImpl implements StorageBookingRepository {

    private final StorageBookingPersistenceRepository storageBookingPersistenceRepository;

    public StorageBookingRepositoryImpl(StorageBookingPersistenceRepository storageBookingPersistenceRepository) {
        this.storageBookingPersistenceRepository = storageBookingPersistenceRepository;
    }

    @Override
    public Optional<StorageBooking> findById(Long id) {
        return storageBookingPersistenceRepository.findById(id).map(StorageBookingPersistenceAssembler::toDomainFromPersistence);
    }

    @Override
    public StorageBooking save(StorageBooking storageBooking) {
        var entity = StorageBookingPersistenceAssembler.toPersistenceFromDomain(storageBooking);
        var persisted = storageBookingPersistenceRepository.saveAndFlush(entity);
        return StorageBookingPersistenceAssembler.toDomainFromPersistence(persisted);
    }
}
