package com.acme.hello.platform.eb7793u20241a195.storage.interfaces.rest.resources;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(name = "ColdRoomResponse", description = "Cold room with its calculated status")
public record ColdRoomResource(
    @Schema(description = "Cold room identifier", example = "1")
    Long id,

    @Schema(description = "Room code with format CC-XXXXXX", example = "CC-420001")
    String roomCode,

    @Schema(description = "Location code", example = "LIM01")
    String locationCode,

    @Schema(description = "Capacity available for new bookings")
    StorageCapacityResource availableCapacity,

    @Schema(description = "Active booking occupying the reception point", example = "null", nullable = true)
    @JsonInclude(JsonInclude.Include.ALWAYS)
    Long activeBookingId,

    @Schema(description = "Calculated room status", example = "AVAILABLE", allowableValues = {"AVAILABLE", "UNAVAILABLE"})
    String roomStatus
) {
}
