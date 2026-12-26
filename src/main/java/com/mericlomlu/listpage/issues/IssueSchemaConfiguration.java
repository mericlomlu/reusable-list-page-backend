package com.mericlomlu.listpage.issues;

import io.swagger.v3.oas.models.media.JsonSchema;
import io.swagger.v3.oas.models.media.Schema;
import java.util.List;
import org.springdoc.core.customizers.OpenApiCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
class IssueSchemaConfiguration {

  @Bean
  OpenApiCustomizer unassignedIssuesHaveNullAssignee() {
    return openApi -> {
      Schema<?> issue = openApi.getComponents().getSchemas().get("IssueRecord");
      issue.addProperty(
          "assignee",
          new JsonSchema()
              .oneOf(
                  List.of(
                      new JsonSchema().$ref("#/components/schemas/IssueAssignee"),
                      new JsonSchema().typesItem("null"))));
      issue.addRequiredItem("assignee");
    };
  }
}
