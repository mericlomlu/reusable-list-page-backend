package com.mericlomlu.listpage.components;

import com.mericlomlu.listpage.shared.WireValue;

public enum ComponentSort implements WireValue {
  UPDATED("updated"),
  NAME("name"),
  STATUS("status");

  private final String value;

  ComponentSort(String value) {
    this.value = value;
  }

  @Override
  public String value() {
    return value;
  }
}
