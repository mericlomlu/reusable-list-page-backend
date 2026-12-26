package com.mericlomlu.listpage.deployments;

import com.mericlomlu.listpage.shared.WireValue;

public enum DeploymentSort implements WireValue {
  NEWEST("newest"),
  OLDEST("oldest");

  private final String value;

  DeploymentSort(String value) {
    this.value = value;
  }

  @Override
  public String value() {
    return value;
  }
}
