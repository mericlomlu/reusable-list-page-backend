package com.mericlomlu.listpage.issues;

import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import org.jspecify.annotations.Nullable;

public record IssueRecord(
    @NotNull String id,
    @NotNull int number,
    @NotNull String title,
    @NotNull IssueStatus status,
    @NotNull IssuePriority priority,
    @NotNull IssueLabel label,
    @Nullable IssueAssignee assignee,
    @NotNull LocalDate createdAt,
    @NotNull LocalDate updatedAt) {}
