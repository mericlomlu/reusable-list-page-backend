package com.mericlomlu.listpage.shared;

import static org.springframework.http.MediaType.APPLICATION_PROBLEM_JSON_VALUE;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.Operation;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.media.Content;
import io.swagger.v3.oas.models.media.MediaType;
import io.swagger.v3.oas.models.media.Schema;
import io.swagger.v3.oas.models.responses.ApiResponse;
import io.swagger.v3.oas.models.servers.Server;
import java.util.List;
import org.springdoc.core.customizers.OpenApiCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
class OpenApiConfiguration {

  @Bean
  OpenAPI openApi() {
    return new OpenAPI()
        .info(
            new Info()
                .title("Reusable List Page API")
                .description("Read-only lists of synthetic showcase data.")
                .version("v1"))
        .servers(List.of(new Server().url("/")));
  }

  @Bean
  OpenApiCustomizer badRequestResponses() {
    return openApi ->
        openApi.getPaths().values().stream()
            .flatMap(path -> path.readOperations().stream())
            .forEach(OpenApiConfiguration::addBadRequestResponse);
  }

  private static void addBadRequestResponse(Operation operation) {
    var problemDetail = new Schema<>().$ref("ProblemDetail");
    var content =
        new Content()
            .addMediaType(APPLICATION_PROBLEM_JSON_VALUE, new MediaType().schema(problemDetail));
    operation
        .getResponses()
        .addApiResponse("400", new ApiResponse().description("Bad Request").content(content));
  }
}
