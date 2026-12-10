package com.acme.hello.platform.eb7793u20241a195.storage.application.commandservices;

import com.acme.hello.platform.eb7793u20241a195.shared.application.result.ApplicationError;
import com.acme.hello.platform.eb7793u20241a195.shared.application.result.Result;
import com.acme.hello.platform.eb7793u20241a195.storage.application.commands.CreateStorageBookingCommand;
import com.acme.hello.platform.eb7793u20241a195.storage.domain.model.aggregates.StorageBooking;

public interface StorageBookingCommandService {
    Result<StorageBooking, ApplicationError> handle(CreateStorageBookingCommand command);
}
