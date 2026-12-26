package com.mericlomlu.listpage.issues;

import com.mericlomlu.listpage.shared.WireValue;

public enum IssuePriority implements WireValue {
  HIGH("high"),
  MEDIUM("medium"),
  LOW("low");

  private final String value;

  IssuePriority(String value) {
    this.value = value;
  }

  @Override
  public String value() {
    return value;
  }
}
