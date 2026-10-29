package com.restaurant.backend.api.mappers;

import com.restaurant.backend.api.DTOs.responses.GetItemResponse;
import com.restaurant.backend.bll.domains.ItemDomain;
import org.springframework.stereotype.Component;

@Component
public class ItemDomainDTOMapper {

    public GetItemResponse ToResponse(ItemDomain itemDomain) {
        return new GetItemResponse(
                itemDomain.getId(),
                itemDomain.getName(),
                itemDomain.getPrice(),
                itemDomain.getDescription(),
                itemDomain.getCategory(),
                itemDomain.getStatus(),
                itemDomain.getImageUrl()
        );
    }
}
