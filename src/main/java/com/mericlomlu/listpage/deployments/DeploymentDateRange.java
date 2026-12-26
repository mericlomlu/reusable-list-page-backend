package com.mericlomlu.listpage.deployments;

import com.mericlomlu.listpage.shared.WireValue;
import java.time.Duration;

public enum DeploymentDateRange implements WireValue {
  LAST_24_HOURS("24h", Duration.ofHours(24)),
  LAST_7_DAYS("7d", Duration.ofDays(7)),
  LAST_30_DAYS("30d", Duration.ofDays(30));

  private final String value;
  private final Duration duration;

  DeploymentDateRange(String value, Duration duration) {
    this.value = value;
    this.duration = duration;
  }

  @Override
  public String value() {
    return value;
  }

  long minutes() {
    return duration.toMinutes();
  }
}
