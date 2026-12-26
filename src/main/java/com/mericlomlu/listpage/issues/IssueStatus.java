package com.mericlomlu.listpage.issues;

import com.mericlomlu.listpage.shared.WireValue;

public enum IssueStatus implements WireValue {
  OPEN("open"),
  IN_PROGRESS("in_progress"),
  CLOSED("closed");

  private final String value;

  IssueStatus(String value) {
    this.value = value;
  }

  @Override
  public String value() {
    return value;
  }
}
