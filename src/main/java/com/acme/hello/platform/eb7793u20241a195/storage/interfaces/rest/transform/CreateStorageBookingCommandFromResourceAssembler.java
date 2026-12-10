package com.acme.hello.platform.eb7793u20241a195.storage.interfaces.rest.transform;

import com.acme.hello.platform.eb7793u20241a195.storage.application.commands.CreateStorageBookingCommand;
import com.acme.hello.platform.eb7793u20241a195.storage.domain.model.valueobjects.CustomerCode;
import com.acme.hello.platform.eb7793u20241a195.storage.interfaces.rest.resources.CreateStorageBookingResource;

public class CreateStorageBookingCommandFromResourceAssembler {
    public static CreateStorageBookingCommand toCommandFromResource(CreateStorageBookingResource resource) {
        var capacity = StorageCapacityResourceFromValueObjectAssembler.toValueObjectFromResource(resource.requestedCapacity());
        return new CreateStorageBookingCommand(
                resource.roomId(),
                new CustomerCode(resource.customerCode()),
                capacity,
                resource.requestedAt());
    }
}
