package com.mericlomlu.listpage.packages;

import com.mericlomlu.listpage.shared.PageResult;
import com.mericlomlu.listpage.shared.PageWindow;
import org.springframework.stereotype.Service;

@Service
class PackageService {

  private final PackageRepository repository;

  PackageService(PackageRepository repository) {
    this.repository = repository;
  }

  PageResult<PackageRecord> find(PackageFilter filter, PackageSort sort, int page, int pageSize) {
    long total = repository.count(filter);
    var window = PageWindow.clamp(page, pageSize, total);
    return new PageResult<>(repository.find(filter, sort, window), total, window.page());
  }
}
