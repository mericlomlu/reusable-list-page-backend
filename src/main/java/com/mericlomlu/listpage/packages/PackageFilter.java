package com.mericlomlu.listpage.packages;

import com.mericlomlu.listpage.shared.SearchTerm;
import java.util.List;

record PackageFilter(
    SearchTerm search,
    List<PackageDependencyType> dependencyType,
    List<PackageUpdateStatus> updateStatus) {}
