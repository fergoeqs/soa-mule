package org.fergoeqs.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.fergoeqs.dtos.FilterByTurnoverRestRequest;
import org.fergoeqs.dtos.FilterRequestDTO;
import org.fergoeqs.soap.*;
import org.springframework.stereotype.Service;
import org.springframework.ws.client.core.WebServiceTemplate;
import org.springframework.ws.soap.client.core.SoapActionCallback;

import javax.xml.bind.JAXBElement;

@Service
@RequiredArgsConstructor
public class SoapFacadeClient {

    private final WebServiceTemplate webServiceTemplate;
    private final ObjectFactory objectFactory;
    private final ObjectMapper objectMapper;

    public Object filterByTurnover(FilterByTurnoverRestRequest body) {
        FilterByTurnoverRequest req = new FilterByTurnoverRequest();
        req.setMinAnnualTurnover(body.minAnnualTurnover());
        req.setMaxAnnualTurnover(body.maxAnnualTurnover());
        req.setPage(body.page() == null ? 0 : body.page());
        req.setSize(body.size() == null ? 20 : body.size());

        if (body.filters() != null && !body.filters().isEmpty()) {
            FilterConditions fc = new FilterConditions();
            body.filters().forEach(f -> {
                FilterCondition x = new FilterCondition();
                x.setField(f.field());
                x.setOperator(f.operator());
                x.setValueObject(f.value());
                fc.getFilter().add(x);
            });
            req.setFilters(fc);
        }

        if (body.sort() != null && !body.sort().isEmpty()) {
            SortOptions so = new SortOptions();
            body.sort().forEach(s -> {
                SortOption x = new SortOption();
                x.setField(s.field());
                x.setDirection(s.direction());
                x.setPriority(s.priority());
                so.getSortOption().add(x);
            });
            req.setSort(so);
        }

        JAXBElement<FilterByTurnoverRequest> el = objectFactory.createFilterByTurnoverRequest(req);

        @SuppressWarnings("unchecked")
        JAXBElement<FilterByTurnoverResponse> resp =
                (JAXBElement<FilterByTurnoverResponse>) webServiceTemplate.marshalSendAndReceive(
                        el,
                        new SoapActionCallback("http://fergoeqs.org/orgdirectory/FilterByTurnoverRequest")
                );

        return parseResult(resp.getValue().getResult());
    }

    public Object orderOrganizations(FilterRequestDTO body) {
        OrderOrganizationsRequest req = new OrderOrganizationsRequest();
        req.setPage(body.page() == null ? 0 : body.page());
        req.setSize(body.size() == null ? 20 : body.size());

        SortOptions so = new SortOptions();
        if (body.sort() != null) {
            body.sort().forEach(s -> {
                SortOption x = new SortOption();
                x.setField(s.field());
                x.setDirection(s.direction());
                x.setPriority(s.priority());
                so.getSortOption().add(x);
            });
        }
        req.setSort(so);

        if (body.filters() != null && !body.filters().isEmpty()) {
            FilterConditions fc = new FilterConditions();
            body.filters().forEach(f -> {
                FilterCondition x = new FilterCondition();
                x.setField(f.field());
                x.setOperator(f.operator());
                x.setValueObject(f.value());
                fc.getFilter().add(x);
            });
            req.setFilters(fc);
        }

        JAXBElement<OrderOrganizationsRequest> el = objectFactory.createOrderOrganizationsRequest(req);

        @SuppressWarnings("unchecked")
        JAXBElement<OrderOrganizationsResponse> resp =
                (JAXBElement<OrderOrganizationsResponse>) webServiceTemplate.marshalSendAndReceive(
                        el,
                        new SoapActionCallback("http://fergoeqs.org/orgdirectory/OrderOrganizationsRequest")
                );

        return parseResult(resp.getValue().getResult());
    }

    private Object parseResult(Object result) {
        if (result instanceof String) {
            try {
                return objectMapper.readValue((String) result, Object.class);
            } catch (JsonProcessingException e) {
                return result;
            }
        }
        return result;
    }
}
