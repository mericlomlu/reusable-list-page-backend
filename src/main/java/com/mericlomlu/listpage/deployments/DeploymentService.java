package com.mericlomlu.listpage.deployments;

import com.mericlomlu.listpage.shared.PageResult;
import com.mericlomlu.listpage.shared.PageWindow;
import org.springframework.stereotype.Service;

@Service
class DeploymentService {

  private final DeploymentRepository repository;

  DeploymentService(DeploymentRepository repository) {
    this.repository = repository;
  }

  PageResult<DeploymentRecord> find(
      DeploymentFilter filter, DeploymentSort sort, int page, int pageSize) {
    long total = repository.count(filter);
    var window = PageWindow.clamp(page, pageSize, total);
    return new PageResult<>(repository.find(filter, sort, window), total, window.page());
  }
}
