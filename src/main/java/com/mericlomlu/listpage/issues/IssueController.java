package com.mericlomlu.listpage.issues;

import com.mericlomlu.listpage.shared.PageResult;
import com.mericlomlu.listpage.shared.SearchTerm;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.util.List;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path = "/api/v1/issues", produces = MediaType.APPLICATION_JSON_VALUE)
@Tag(name = "Issues")
class IssueController {

  private final IssueService service;

  IssueController(IssueService service) {
    this.service = service;
  }

  @GetMapping
  PageResult<IssueRecord> listIssues(
      @RequestParam(defaultValue = "") @Size(max = 200) @Pattern(regexp = "[^\\x00]*")
          String search,
      @RequestParam(defaultValue = "") List<IssueStatus> status,
      @RequestParam(defaultValue = "") List<IssuePriority> priority,
      @RequestParam(defaultValue = "") List<IssueLabel> label,
      @RequestParam(defaultValue = "")
          List<@Size(max = 200) @Pattern(regexp = "[^\\x00]*") String> assignee,
      @RequestParam(defaultValue = "updated") IssueSort sort,
      @RequestParam(defaultValue = "1") @Min(1) @Max(1_000_000) int page,
      @RequestParam(defaultValue = "8") @Min(1) @Max(100) int pageSize) {
    var filter = new IssueFilter(SearchTerm.of(search), status, priority, label, assignee);
    return service.find(filter, sort, page, pageSize);
  }
}
