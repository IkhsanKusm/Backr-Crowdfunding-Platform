package com.project.backr.dto.tier;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class TierResponse {
    private String id;
    private String name;
    private Long price;
    private String description;
}
