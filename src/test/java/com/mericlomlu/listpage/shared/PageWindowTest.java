package com.mericlomlu.listpage.shared;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class PageWindowTest {

  @ParameterizedTest
  @CsvSource({"1,0,1,0", "9,0,1,0", "1,8,1,0", "2,8,1,0", "2,9,2,8", "99,26,4,24"})
  void clampsToTheLastPage(int requested, long total, int page, long offset) {
    var window = PageWindow.clamp(requested, 8, total);

    assertThat(window.page()).isEqualTo(page);
    assertThat(window.offset()).isEqualTo(offset);
  }
}
