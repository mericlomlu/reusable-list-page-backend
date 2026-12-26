package com.mericlomlu.listpage.deployments;

import com.mericlomlu.listpage.shared.WireValue;

public enum DeploymentStatus implements WireValue {
  QUEUED("queued"),
  BUILDING("building"),
  READY("ready"),
  FAILED("failed"),
  CANCELED("canceled");

  private final String value;

  DeploymentStatus(String value) {
    this.value = value;
  }

  @Override
  public String value() {
    return value;
  }
}
