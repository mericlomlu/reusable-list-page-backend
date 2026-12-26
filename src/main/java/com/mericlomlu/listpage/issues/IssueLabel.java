package com.mericlomlu.listpage.issues;

import com.mericlomlu.listpage.shared.WireValue;

public enum IssueLabel implements WireValue {
  BUG("bug"),
  ENHANCEMENT("enhancement"),
  UX("ux"),
  CONTENT("content"),
  DOCS("docs"),
  PERFORMANCE("performance");

  private final String value;

  IssueLabel(String value) {
    this.value = value;
  }

  @Override
  public String value() {
    return value;
  }
}
