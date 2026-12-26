package com.mericlomlu.listpage.shared;

import jakarta.validation.constraints.NotNull;
import java.util.List;

public record PageResult<T>(@NotNull List<T> records, @NotNull long total, @NotNull int page) {}
