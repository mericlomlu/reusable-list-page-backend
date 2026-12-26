package com.mericlomlu.listpage.shared;

public record PageWindow(int page, int size) {

  public static PageWindow clamp(int requestedPage, int size, long total) {
    long lastPage = Math.max(1, Math.ceilDiv(total, size));
    return new PageWindow((int) Math.min(requestedPage, lastPage), size);
  }

  public long offset() {
    return (page - 1L) * size;
  }
}
