package com.mericlomlu.listpage.issues;

import com.mericlomlu.listpage.shared.PageResult;
import com.mericlomlu.listpage.shared.PageWindow;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
class IssueService {

  private final IssueRepository repository;

  IssueService(IssueRepository repository) {
    this.repository = repository;
  }

  @Transactional(readOnly = true)
  PageResult<IssueRecord> find(IssueFilter filter, IssueSort sort, int page, int pageSize) {
    long total = repository.count(filter);
    var window = PageWindow.clamp(page, pageSize, total);
    return new PageResult<>(repository.find(filter, sort, window), total, window.page());
  }
}
