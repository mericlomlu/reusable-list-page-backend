package com.mericlomlu.listpage.packages;

import com.mericlomlu.listpage.shared.WireValue;

public enum PackageSort implements WireValue {
  VERSION("version"),
  NAME("name"),
  UPDATE_STATUS("updateStatus");

  private final String value;

  PackageSort(String value) {
    this.value = value;
  }

  @Override
  public String value() {
    return value;
  }
}
