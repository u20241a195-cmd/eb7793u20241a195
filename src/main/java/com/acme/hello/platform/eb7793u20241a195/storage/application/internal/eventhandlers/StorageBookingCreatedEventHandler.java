package com.acme.hello.platform.eb7793u20241a195.storage.application.internal.eventhandlers;

import com.acme.hello.platform.eb7793u20241a195.storage.domain.exceptions.ColdRoomNotEligibleForBookingException;
import com.acme.hello.platform.eb7793u20241a195.storage.domain.model.events.StorageBookingCreatedEvent;
import com.acme.hello.platform.eb7793u20241a195.storage.domain.repositories.ColdRoomRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class StorageBookingCreatedEventHandler {
    private final ColdRoomRepository coldRoomRepository;

    public StorageBookingCreatedEventHandler(ColdRoomRepository coldRoomRepository) {
        this.coldRoomRepository = coldRoomRepository;
    }

    @EventListener(StorageBookingCreatedEvent.class)
    public void on(StorageBookingCreatedEvent event) {
        var roomid = event.getRoomId();
        var room = coldRoomRepository.findById(roomid)
                .orElseThrow(() -> new ColdRoomNotEligibleForBookingException(roomid));

        if (room.hasProcessedBooking(event.getBookingId())) {
            log.info("Storage booking {} was already processed for cold room {}", event.getBookingId(), roomid);
            return;
        }

        var requested = event.getRequestedCapacity();
        if (!room.isEligibleForBooking() || !room.operatesInSameUnitAs(requested) || !room.canAccommodate(requested)) {
            throw new ColdRoomNotEligibleForBookingException(roomid);
        }

        room.subtractCapacity(requested);
        room.assignActiveBooking(event.getBookingId());
        coldRoomRepository.save(room);
    }
}
