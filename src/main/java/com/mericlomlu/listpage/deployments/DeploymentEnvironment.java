package com.mericlomlu.listpage.deployments;

import com.mericlomlu.listpage.shared.WireValue;

public enum DeploymentEnvironment implements WireValue {
  PRODUCTION("production"),
  PREVIEW("preview"),
  STAGING("staging");

  private final String value;

  DeploymentEnvironment(String value) {
    this.value = value;
  }

  @Override
  public String value() {
    return value;
  }
}
