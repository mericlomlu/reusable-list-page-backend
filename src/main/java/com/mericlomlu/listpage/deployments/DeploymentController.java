package com.mericlomlu.listpage.deployments;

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
@RequestMapping(path = "/api/v1/deployments", produces = MediaType.APPLICATION_JSON_VALUE)
@Tag(name = "Deployments")
class DeploymentController {

  private final DeploymentService service;

  DeploymentController(DeploymentService service) {
    this.service = service;
  }

  @GetMapping
  PageResult<DeploymentRecord> listDeployments(
      @RequestParam(defaultValue = "") @Size(max = 200) @Pattern(regexp = "[^\\x00]*")
          String search,
      @RequestParam(defaultValue = "") List<DeploymentStatus> status,
      @RequestParam(defaultValue = "") List<DeploymentEnvironment> environment,
      @RequestParam(defaultValue = "")
          List<@Size(max = 200) @Pattern(regexp = "[^\\x00]*") String> branch,
      @RequestParam(required = false) DeploymentDateRange dateRange,
      @RequestParam(defaultValue = "newest") DeploymentSort sort,
      @RequestParam(defaultValue = "1") @Min(1) @Max(1_000_000) int page,
      @RequestParam(defaultValue = "8") @Min(1) @Max(100) int pageSize) {
    var filter =
        new DeploymentFilter(SearchTerm.of(search), status, environment, branch, dateRange);
    return service.find(filter, sort, page, pageSize);
  }
}
