package com.mericlomlu.listpage.packages;

import com.mericlomlu.listpage.shared.WireValue;

public enum PackageDependencyType implements WireValue {
  DEPENDENCY("dependency"),
  DEV_DEPENDENCY("devDependency");

  private final String value;

  PackageDependencyType(String value) {
    this.value = value;
  }

  @Override
  public String value() {
    return value;
  }
}
