package com.mericlomlu.listpage.components;

import com.mericlomlu.listpage.shared.PageResult;
import com.mericlomlu.listpage.shared.PageWindow;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
class ComponentService {

  private final ComponentRepository repository;

  ComponentService(ComponentRepository repository) {
    this.repository = repository;
  }

  @Transactional(readOnly = true)
  PageResult<ComponentRecord> find(
      ComponentFilter filter, ComponentSort sort, int page, int pageSize) {
    long total = repository.count(filter);
    var window = PageWindow.clamp(page, pageSize, total);
    return new PageResult<>(repository.find(filter, sort, window), total, window.page());
  }
}
