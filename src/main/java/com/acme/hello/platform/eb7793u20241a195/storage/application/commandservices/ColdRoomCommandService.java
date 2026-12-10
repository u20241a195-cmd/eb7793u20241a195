package com.acme.hello.platform.eb7793u20241a195.storage.application.commandservices;

import com.acme.hello.platform.eb7793u20241a195.storage.application.commands.SeedColdRoomsCommand;

public interface ColdRoomCommandService {
    void handle(SeedColdRoomsCommand command);
}
