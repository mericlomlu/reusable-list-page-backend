package com.mericlomlu.listpage.shared;

import com.fasterxml.jackson.annotation.JsonValue;
import java.util.Arrays;
import java.util.List;

public interface WireValue {

  @JsonValue
  String value();

  static <T extends WireValue> T parse(Class<T> type, String value) {
    return Arrays.stream(type.getEnumConstants())
        .filter(constant -> constant.value().equals(value))
        .findFirst()
        .orElseThrow(
            () -> new IllegalArgumentException("Unknown " + type.getSimpleName() + " value"));
  }

  static String[] toArray(List<? extends WireValue> values) {
    return values.stream().map(WireValue::value).toArray(String[]::new);
  }
}
