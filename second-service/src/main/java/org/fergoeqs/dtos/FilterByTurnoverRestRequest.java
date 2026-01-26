package org.fergoeqs.dtos;

import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;
import java.util.List;

public record FilterByTurnoverRestRequest(
        @NotNull Integer minAnnualTurnover,
        @NotNull Integer maxAnnualTurnover,
        List<FilterConditionDTO> filters,
        List<SortOptionDTO> sort,
        @Min(0) Integer page,
        @Min(1) Integer size
) {}
