package com.acme.hello.platform.eb7793u20241a195.storage.infrastructure.persistence.jpa.repositories;

import com.acme.hello.platform.eb7793u20241a195.storage.infrastructure.persistence.jpa.entities.ColdRoomPersistenceEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ColdRoomPersistenceRepository extends JpaRepository<ColdRoomPersistenceEntity, Long> {
    boolean existsByRoomCode(String roomCode);
}
