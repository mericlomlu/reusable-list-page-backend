package com.mericlomlu.listpage.components;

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
@RequestMapping(path = "/api/v1/components", produces = MediaType.APPLICATION_JSON_VALUE)
@Tag(name = "Components")
class ComponentController {

  private final ComponentService service;

  ComponentController(ComponentService service) {
    this.service = service;
  }

  @GetMapping
  PageResult<ComponentRecord> listComponents(
      @RequestParam(defaultValue = "") @Size(max = 200) @Pattern(regexp = "[^\\x00]*")
          String search,
      @RequestParam(defaultValue = "") List<ComponentCategory> category,
      @RequestParam(defaultValue = "") List<ComponentFramework> framework,
      @RequestParam(defaultValue = "") List<ComponentStatus> status,
      @RequestParam(defaultValue = "updated") ComponentSort sort,
      @RequestParam(defaultValue = "1") @Min(1) @Max(1_000_000) int page,
      @RequestParam(defaultValue = "8") @Min(1) @Max(100) int pageSize) {
    var filter = new ComponentFilter(SearchTerm.of(search), category, framework, status);
    return service.find(filter, sort, page, pageSize);
  }
}
