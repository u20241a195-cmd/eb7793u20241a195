package com.acme.hello.platform.eb7793u20241a195.storage.application.internal.commandservices;

import com.acme.hello.platform.eb7793u20241a195.storage.application.commands.SeedColdRoomsCommand;
import com.acme.hello.platform.eb7793u20241a195.storage.application.commandservices.ColdRoomCommandService;
import com.acme.hello.platform.eb7793u20241a195.storage.domain.model.aggregates.ColdRoom;
import com.acme.hello.platform.eb7793u20241a195.storage.domain.model.valueobjects.CapacityUnit;
import com.acme.hello.platform.eb7793u20241a195.storage.domain.model.valueobjects.RoomCode;
import com.acme.hello.platform.eb7793u20241a195.storage.domain.model.valueobjects.StorageCapacity;
import com.acme.hello.platform.eb7793u20241a195.storage.domain.repositories.ColdRoomRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ColdRoomCommandServiceImpl implements ColdRoomCommandService {
    private final ColdRoomRepository coldRoomRepository;

    public ColdRoomCommandServiceImpl(ColdRoomRepository coldRoomRepository) {
        this.coldRoomRepository = coldRoomRepository;
    }

    @Override
    @Transactional
    public void handle(SeedColdRoomsCommand command) {
        if (coldRoomRepository.count() > 0) {
            return;
        }
        var rooms = List.of(
                new ColdRoom(new RoomCode("CC-420001"), "LIM01", StorageCapacity.of("12000", CapacityUnit.KG)),
                new ColdRoom(new RoomCode("CC-420002"), "LIM02", StorageCapacity.of("85.5", CapacityUnit.TON)),
                new ColdRoom(new RoomCode("CC-420003"), "LIM03", StorageCapacity.of("0", CapacityUnit.KG)),
                new ColdRoom(new RoomCode("CC-420004"), "LIM04", StorageCapacity.of("6450.75", CapacityUnit.KG))
        );
        rooms.forEach(coldRoomRepository::save);
    }
}
