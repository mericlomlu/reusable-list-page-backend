package com.mericlomlu.listpage.shared;

import java.util.Locale;

public record SearchTerm(String value) {

  public static SearchTerm of(String input) {
    return new SearchTerm(input.trim().toLowerCase(Locale.ROOT));
  }
}
