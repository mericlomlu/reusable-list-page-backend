package com.mericlomlu.listpage.components;

import com.mericlomlu.listpage.shared.WireValue;

public enum ComponentStatus implements WireValue {
  STABLE("stable"),
  BETA("beta"),
  DEPRECATED("deprecated");

  private final String value;

  ComponentStatus(String value) {
    this.value = value;
  }

  @Override
  public String value() {
    return value;
  }
}
