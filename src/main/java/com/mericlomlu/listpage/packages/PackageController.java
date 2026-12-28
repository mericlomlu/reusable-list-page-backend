package com.mericlomlu.listpage.packages;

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
@RequestMapping(path = "/api/v1/packages", produces = MediaType.APPLICATION_JSON_VALUE)
@Tag(name = "Packages")
class PackageController {

  private final PackageService service;

  PackageController(PackageService service) {
    this.service = service;
  }

  @GetMapping
  PageResult<PackageRecord> listPackages(
      @RequestParam(defaultValue = "") @Size(max = 200) @Pattern(regexp = "[^\\x00]*")
          String search,
      @RequestParam(defaultValue = "") List<PackageDependencyType> dependencyType,
      @RequestParam(defaultValue = "") List<PackageUpdateStatus> updateStatus,
      @RequestParam(defaultValue = "version") PackageSort sort,
      @RequestParam(defaultValue = "1") @Min(1) @Max(1_000_000) int page,
      @RequestParam(defaultValue = "8") @Min(1) @Max(100) int pageSize) {
    var filter = new PackageFilter(SearchTerm.of(search), dependencyType, updateStatus);
    return service.find(filter, sort, page, pageSize);
  }
}
