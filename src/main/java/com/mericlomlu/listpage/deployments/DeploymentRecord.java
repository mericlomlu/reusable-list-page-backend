package com.mericlomlu.listpage.deployments;

import jakarta.validation.constraints.NotNull;
import java.time.Instant;

public record DeploymentRecord(
    @NotNull String id,
    @NotNull String branch,
    @NotNull String commitMessage,
    @NotNull DeploymentEnvironment environment,
    @NotNull DeploymentStatus status,
    @NotNull Instant deployedAt) {}
