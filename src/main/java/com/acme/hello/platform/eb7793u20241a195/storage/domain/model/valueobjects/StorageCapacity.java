package com.acme.hello.platform.eb7793u20241a195.storage.domain.model.valueobjects;

import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

@NullMarked
public record StorageCapacity(BigDecimal amount, CapacityUnit unit) {

    private static final int SCALE = 2;
    private static final BigDecimal MAX_AMOUNT = new BigDecimal("9999999999999.99");

    public StorageCapacity {
        if (amount == null) {
            throw new IllegalArgumentException("Storage capacity amount cannot be null");
        }
        if (unit == null) {
            throw new IllegalArgumentException("Storage capacity unit cannot be null");
        }
        if (amount.signum() < 0) {
            throw new IllegalArgumentException("Storage capacity amount cannot be negative");
        }
        if (amount.stripTrailingZeros().scale() > SCALE) {
            throw new IllegalArgumentException("Storage capacity amount cannot have more than two decimal places");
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

    public boolean hasSameUnitAs(@Nullable StorageCapacity other) {
        return other != null && this.unit == other.unit;
    }

    public boolean isGreaterThan(StorageCapacity other) {
        requireSameUnit(other);
        return this.amount.compareTo(other.amount) > 0;
    }

    public StorageCapacity subtract(StorageCapacity other) {
        requireSameUnit(other);
        var remaining = this.amount.subtract(other.amount);
        if (remaining.signum() < 0) {
            throw new IllegalArgumentException("Storage capacity subtraction cannot produce a negative amount");
        }
        return new StorageCapacity(remaining, this.unit);
    }

    private void requireSameUnit(@Nullable StorageCapacity other) {
        if (other == null) {
            throw new IllegalArgumentException("Storage capacity cannot be null");
        }
        if (this.unit != other.unit) {
            throw new IllegalArgumentException("Storage capacity units must match");
        }
    }

    @Override
    public boolean equals(@Nullable Object o) {
        if (this == o) return true;
        if (!(o instanceof StorageCapacity that)) return false;
        return unit == that.unit && amount.compareTo(that.amount) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(amount.stripTrailingZeros(), unit);
    }
}
