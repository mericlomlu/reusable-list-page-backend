package com.mericlomlu.listpage.deployments;

import com.mericlomlu.listpage.shared.PageResult;
import com.mericlomlu.listpage.shared.PageWindow;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
class DeploymentService {

  private final DeploymentRepository repository;

  DeploymentService(DeploymentRepository repository) {
    this.repository = repository;
  }

  @Transactional(readOnly = true)
  PageResult<DeploymentRecord> find(
      DeploymentFilter filter, DeploymentSort sort, int page, int pageSize) {
    long total = repository.count(filter);
    var window = PageWindow.clamp(page, pageSize, total);
    return new PageResult<>(repository.find(filter, sort, window), total, window.page());
  }
}
