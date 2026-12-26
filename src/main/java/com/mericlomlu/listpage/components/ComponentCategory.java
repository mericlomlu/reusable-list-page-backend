package com.mericlomlu.listpage.components;

import com.mericlomlu.listpage.shared.WireValue;

public enum ComponentCategory implements WireValue {
  FORMS("forms"),
  NAVIGATION("navigation"),
  FEEDBACK("feedback"),
  DATA_DISPLAY("data-display"),
  OVERLAYS("overlays");

  private final String value;

  ComponentCategory(String value) {
    this.value = value;
  }

  @Override
  public String value() {
    return value;
  }
}
