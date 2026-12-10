package com.acme.hello.platform.eb7793u20241a195.storage.application.internal.eventhandlers;

import com.acme.hello.platform.eb7793u20241a195.storage.application.commands.SeedColdRoomsCommand;
import com.acme.hello.platform.eb7793u20241a195.storage.application.commandservices.ColdRoomCommandService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;

@Service
@Slf4j
public class ApplicationReadyEventHandler {
    private final ColdRoomCommandService coldRoomCommandService;

    public ApplicationReadyEventHandler(ColdRoomCommandService coldRoomCommandService) {
        this.coldRoomCommandService = coldRoomCommandService;
    }

    @EventListener
    public void on(ApplicationReadyEvent event) {
        var appname = event.getApplicationContext().getId();
        log.info("Starting to verify if cold rooms seeding is needed for {} at {}", appname, currentTimestamp());
        var seedCommand = new SeedColdRoomsCommand();
        coldRoomCommandService.handle(seedCommand);
        log.info("Cold rooms seeding verification finished for {} at {}", appname, currentTimestamp());
    }

    private Timestamp currentTimestamp() {
        return new Timestamp(System.currentTimeMillis());
    }
}
