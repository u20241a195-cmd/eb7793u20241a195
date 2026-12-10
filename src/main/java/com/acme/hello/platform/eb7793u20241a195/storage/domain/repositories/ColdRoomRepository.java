package com.acme.hello.platform.eb7793u20241a195.storage.domain.repositories;

import com.acme.hello.platform.eb7793u20241a195.storage.domain.model.aggregates.ColdRoom;

import java.util.List;
import java.util.Optional;

public interface ColdRoomRepository {
    Optional<ColdRoom> findById(Long id);

    List<ColdRoom> findAll();

    ColdRoom save(ColdRoom coldRoom);

    boolean existsByRoomCode(String roomCode);

    long count();
}
