package com.mericlomlu.listpage.issues;

import jakarta.validation.constraints.NotNull;

public record IssueAssignee(@NotNull String id, @NotNull String name, @NotNull String initials) {}
