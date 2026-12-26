package com.mericlomlu.listpage.packages;

import com.mericlomlu.listpage.shared.WireValue;

public enum PackageUpdateStatus implements WireValue {
  UP_TO_DATE("up-to-date"),
  MINOR_UPDATE("minor-update"),
  OUTDATED("outdated");

  private final String value;

  PackageUpdateStatus(String value) {
    this.value = value;
  }

  @Override
  public String value() {
    return value;
  }
}
