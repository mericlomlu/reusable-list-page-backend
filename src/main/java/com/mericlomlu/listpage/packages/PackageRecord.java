package com.mericlomlu.listpage.packages;

import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.validation.constraints.NotNull;

public record PackageRecord(
    @NotNull String id,
    @NotNull String name,
    @NotNull String description,
    @NotNull String version,
    @JsonInclude(JsonInclude.Include.NON_NULL) String latestVersion,
    @NotNull PackageDependencyType dependencyType,
    @NotNull PackageUpdateStatus updateStatus) {}
