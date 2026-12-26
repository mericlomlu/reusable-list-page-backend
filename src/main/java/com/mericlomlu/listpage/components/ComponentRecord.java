package com.mericlomlu.listpage.components;

import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

public record ComponentRecord(
    @NotNull String id,
    @NotNull String name,
    @NotNull String description,
    @NotNull ComponentCategory category,
    @NotNull ComponentFramework framework,
    @NotNull ComponentStatus status,
    @NotNull LocalDate updatedAt) {}
