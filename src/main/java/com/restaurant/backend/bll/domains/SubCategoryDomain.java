package com.restaurant.backend.bll.domains;

import lombok.Getter;
import lombok.Setter;

public class SubCategoryDomain {

    @Getter
    @Setter
    private Long id;
    @Getter
    @Setter
    private String name;




    public SubCategoryDomain(Long id, String name){
        this.id = id;
        this.name = name;
    }


}


