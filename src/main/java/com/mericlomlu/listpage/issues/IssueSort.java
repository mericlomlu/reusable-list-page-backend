package com.mericlomlu.listpage.issues;

import com.mericlomlu.listpage.shared.WireValue;

public enum IssueSort implements WireValue {
  UPDATED("updated"),
  CREATED("created");

  private final String value;

  IssueSort(String value) {
    this.value = value;
  }

  @Override
  public String value() {
    return value;
  }
}
