package org.fergoeqs.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.fergoeqs.soap.FilterByTurnoverRequest;
import org.fergoeqs.soap.OrderOrganizationsRequest;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class MuleOrgIntegrationClient {

    private final WebClient webClient;
    private final ObjectMapper objectMapper;

    @Value("${integration.mule.base-url}")
    private String muleBaseUrl;

    public String callFilterByTurnover(FilterByTurnoverRequest req) {
        Map<String, Object> body = new HashMap<>();
        body.put("minAnnualTurnover", req.getMinAnnualTurnover());
        body.put("maxAnnualTurnover", req.getMaxAnnualTurnover());
        body.put("page", req.getPage());
        body.put("size", req.getSize());

        // filters/sort из SOAP кладем “как есть” (Mule будет преобразовывать в JSON для first-service)
        body.put("filters", req.getFilters() == null ? null : req.getFilters().getFilter());
        body.put("sort", req.getSort() == null ? null : req.getSort().getSortOption());

        return webClient.post()
                .uri(muleBaseUrl + "/mule/orgdirectory/filter/turnover")
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(body)
                .retrieve()
                .bodyToMono(String.class)
                .block();
    }

    public String callOrderOrganizations(OrderOrganizationsRequest req) {
        Map<String, Object> body = new HashMap<>();
        body.put("page", req.getPage());
        body.put("size", req.getSize());
        body.put("filters", req.getFilters() == null ? null : req.getFilters().getFilter());
        body.put("sort", req.getSort() == null ? null : req.getSort().getSortOption());

        return webClient.post()
                .uri(muleBaseUrl + "/mule/orgdirectory/order")
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(body)
                .retrieve()
                .bodyToMono(String.class)
                .block();
    }
}
