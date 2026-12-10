package com.acme.hello.platform.eb7793u20241a195.storage.application.internal.commandservices;

import com.acme.hello.platform.eb7793u20241a195.shared.application.result.ApplicationError;
import com.acme.hello.platform.eb7793u20241a195.shared.application.result.Result;
import com.acme.hello.platform.eb7793u20241a195.shared.infrastructure.events.DomainEventPublisher;
import com.acme.hello.platform.eb7793u20241a195.storage.application.commands.CreateStorageBookingCommand;
import com.acme.hello.platform.eb7793u20241a195.storage.application.commandservices.StorageBookingCommandService;
import com.acme.hello.platform.eb7793u20241a195.storage.domain.exceptions.ColdRoomNotEligibleForBookingException;
import com.acme.hello.platform.eb7793u20241a195.storage.domain.model.aggregates.StorageBooking;
import com.acme.hello.platform.eb7793u20241a195.storage.domain.repositories.ColdRoomRepository;
import com.acme.hello.platform.eb7793u20241a195.storage.domain.repositories.StorageBookingRepository;
import org.springframework.dao.OptimisticLockingFailureException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.interceptor.TransactionAspectSupport;

@Service
public class StorageBookingCommandServiceImpl implements StorageBookingCommandService {
    private static final String COLD_ROOM = "cold_room";

    private final StorageBookingRepository storageBookingRepository;
    private final ColdRoomRepository coldRoomRepository;
    private final DomainEventPublisher domainEventPublisher;

    public StorageBookingCommandServiceImpl(StorageBookingRepository storageBookingRepository,
                                            ColdRoomRepository coldRoomRepository,
                                            DomainEventPublisher domainEventPublisher) {
        this.storageBookingRepository = storageBookingRepository;
        this.coldRoomRepository = coldRoomRepository;
        this.domainEventPublisher = domainEventPublisher;
    }

    @Override
    @Transactional
    public Result<StorageBooking, ApplicationError> handle(CreateStorageBookingCommand command) {
        var optionalRoom = coldRoomRepository.findById(command.roomId());
        if (optionalRoom.isEmpty()) {
            return Result.failure(ApplicationError.notFound(COLD_ROOM, String.valueOf(command.roomId())));
        }
        var room = optionalRoom.get();
        var requested = command.requestedCapacity();

        if (!room.isEligibleForBooking()) {
            return Result.failure(ApplicationError.conflict(COLD_ROOM,
                    "Cold room with ID %s is not eligible for booking".formatted(room.getId())));
        }
        if (!room.operatesInSameUnitAs(requested)) {
            return Result.failure(ApplicationError.businessRuleViolation("requested-capacity-unit",
                    "Requested unit %s does not match cold room unit %s".formatted(requested.unit(), room.getAvailableCapacity().unit())));
        }
        if (!room.canAccommodate(requested)) {
            return Result.failure(ApplicationError.businessRuleViolation("requested-capacity-amount",
                    "Requested amount %s exceeds available amount %s".formatted(requested.amount(), room.getAvailableCapacity().amount())));
        }

        var booking = new StorageBooking(command.roomId(), command.customerCode(), requested, command.requestedAt());

        try {
            var saved = storageBookingRepository.save(booking);
            saved.registerCreatedEvent();
            domainEventPublisher.publishAndClearEvents(saved);
            return Result.success(saved);
        } catch (OptimisticLockingFailureException | ColdRoomNotEligibleForBookingException ex) {
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
            return Result.failure(ApplicationError.conflict(COLD_ROOM,
                    "Cold room with ID %s is no longer available for booking".formatted(command.roomId())));
        } catch (RuntimeException ex) {
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
            return Result.failure(ApplicationError.unexpected("storage-booking-creation",
                    ex.getMessage() != null ? ex.getMessage() : "Storage booking could not be registered"));
        }
    }
}
