package com.mericlomlu.listpage.issues;

import com.mericlomlu.listpage.shared.SearchTerm;
import java.util.List;

record IssueFilter(
    SearchTerm search,
    List<IssueStatus> status,
    List<IssuePriority> priority,
    List<IssueLabel> label,
    List<String> assignee) {}
