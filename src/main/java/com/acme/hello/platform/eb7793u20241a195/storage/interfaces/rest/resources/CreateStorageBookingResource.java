package com.acme.hello.platform.eb7793u20241a195.storage.interfaces.rest.resources;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.time.LocalDateTime;

@Schema(
    name = "CreateStorageBookingRequest",
    description = "Request payload for registering a storage booking",
    example = "{\"roomId\": 1, \"customerCode\": \"CLI782\", \"requestedCapacity\": {\"amount\": 500.00, \"unit\": \"KG\"}, \"requestedAt\": \"2026-12-10 09:30:00\"}"
)
public record CreateStorageBookingResource(
    @Schema(description = "Cold room identifier", example = "1")
    @NotNull(message = "{validation.not-null}")
    @Positive(message = "{validation.positive}")
    Long roomId,

    @Schema(description = "Customer code: 3 uppercase letters and 3 digits", example = "CLI782")
    @NotBlank(message = "{validation.not-blank}")
    String customerCode,

    @Schema(description = "Requested storage capacity")
    @NotNull(message = "{validation.not-null}")
    @Valid
    StorageCapacityResource requestedCapacity,

    @Schema(description = "Request date and time", example = "2026-12-10 09:30:00", type = "string", pattern = "yyyy-MM-dd HH:mm:ss")
    @NotNull(message = "{validation.not-null}")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    LocalDateTime requestedAt
) {
}
