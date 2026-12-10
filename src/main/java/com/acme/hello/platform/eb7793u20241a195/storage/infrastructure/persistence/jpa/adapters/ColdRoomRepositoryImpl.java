package com.acme.hello.platform.eb7793u20241a195.storage.infrastructure.persistence.jpa.adapters;

import com.acme.hello.platform.eb7793u20241a195.storage.domain.model.aggregates.ColdRoom;
import com.acme.hello.platform.eb7793u20241a195.storage.domain.repositories.ColdRoomRepository;
import com.acme.hello.platform.eb7793u20241a195.storage.infrastructure.persistence.jpa.assemblers.ColdRoomPersistenceAssembler;
import com.acme.hello.platform.eb7793u20241a195.storage.infrastructure.persistence.jpa.repositories.ColdRoomPersistenceRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class ColdRoomRepositoryImpl implements ColdRoomRepository {

    private final ColdRoomPersistenceRepository coldRoomPersistenceRepository;

    public ColdRoomRepositoryImpl(ColdRoomPersistenceRepository coldRoomPersistenceRepository) {
        this.coldRoomPersistenceRepository = coldRoomPersistenceRepository;
    }

    @Override
    public Optional<ColdRoom> findById(Long id) {
        return coldRoomPersistenceRepository.findById(id).map(ColdRoomPersistenceAssembler::toDomainFromPersistence);
    }

    @Override
    public List<ColdRoom> findAll() {
        return coldRoomPersistenceRepository.findAll().stream().map(ColdRoomPersistenceAssembler::toDomainFromPersistence).toList();
    }

    @Override
    public ColdRoom save(ColdRoom coldRoom) {
        var toSave = ColdRoomPersistenceAssembler.toPersistenceFromDomain(coldRoom);
        var saved = coldRoomPersistenceRepository.saveAndFlush(toSave);
        return ColdRoomPersistenceAssembler.toDomainFromPersistence(saved);
    }

    @Override
    public boolean existsByRoomCode(String roomCode) {
        return coldRoomPersistenceRepository.existsByRoomCode(roomCode);
    }

    @Override
    public long count() {
        return coldRoomPersistenceRepository.count();
    }
}
