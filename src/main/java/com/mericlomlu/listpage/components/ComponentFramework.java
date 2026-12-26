package com.mericlomlu.listpage.components;

import com.mericlomlu.listpage.shared.WireValue;

public enum ComponentFramework implements WireValue {
  REACT("react"),
  VUE("vue"),
  SVELTE("svelte"),
  ANGULAR("angular");

  private final String value;

  ComponentFramework(String value) {
    this.value = value;
  }

  @Override
  public String value() {
    return value;
  }
}
