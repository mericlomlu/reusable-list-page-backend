package com.mericlomlu.listpage.deployments;

import com.mericlomlu.listpage.shared.SearchTerm;
import java.util.List;

record DeploymentFilter(
    SearchTerm search,
    List<DeploymentStatus> status,
    List<DeploymentEnvironment> environment,
    List<String> branch,
    DeploymentDateRange dateRange) {}
