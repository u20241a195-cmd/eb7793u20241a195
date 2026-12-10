package com.acme.hello.platform.eb7793u20241a195.storage.domain.model.valueobjects;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

public record StorageCapacity(BigDecimal amount, CapacityUnit unit) {

    private static final int SCALE = 2;
    private static final BigDecimal MAX_AMOUNT = new BigDecimal("9999999999999.99");

    public StorageCapacity {
        if (amount == null) {
            throw new IllegalArgumentException("Storage capacity amount must not be null");
        }
        if (unit == null) {
            throw new IllegalArgumentException("Storage capacity unit must not be null");
        }
        if (amount.signum() < 0) {
            throw new IllegalArgumentException("Storage capacity amount must not be negative");
        }
        if (amount.stripTrailingZeros().scale() > SCALE) {
            throw new IllegalArgumentException("Storage capacity amount must have at most two decimal places");
        }
        if (amount.compareTo(MAX_AMOUNT) > 0) {
            throw new IllegalArgumentException("Storage capacity amount must fit in DECIMAL(15,2)");
        }

        amount = amount.setScale(SCALE, RoundingMode.UNNECESSARY);
    }

    public static StorageCapacity of(String amount, CapacityUnit unit) {
        return new StorageCapacity(new BigDecimal(amount), unit);
    }

    public boolean isZero() {
        return amount.signum() == 0;
    }

    public boolean isPositive() {
        return amount.signum() > 0;
    }

    public boolean hasSameUnitAs(StorageCapacity other) {
        return other != null && this.unit == other.unit;
    }

    public boolean isGreaterThan(StorageCapacity other) {
        requireSameUnit(other);
        return this.amount.compareTo(other.amount) > 0;
    }

    public StorageCapacity subtract(StorageCapacity other) {
        requireSameUnit(other);
        var result = this.amount.subtract(other.amount);
        if (result.signum() < 0) {
            throw new IllegalArgumentException("Storage capacity subtraction must not produce a negative amount");
        }
        return new StorageCapacity(result, this.unit);
    }

    private void requireSameUnit(StorageCapacity other) {
        if (other == null) {
            throw new IllegalArgumentException("Storage capacity must not be null");
        }
        if (this.unit != other.unit) {
            throw new IllegalArgumentException("Storage capacity units must match");
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof StorageCapacity other)) return false;
        return unit == other.unit && amount.compareTo(other.amount) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(amount.stripTrailingZeros(), unit);
    }
}
