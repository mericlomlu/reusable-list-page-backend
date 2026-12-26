package com.mericlomlu.listpage.components;

import com.mericlomlu.listpage.shared.SearchTerm;
import java.util.List;

record ComponentFilter(
    SearchTerm search,
    List<ComponentCategory> category,
    List<ComponentFramework> framework,
    List<ComponentStatus> status) {}
