package com.sonar.PhoneShop.util;

import com.sonar.PhoneShop.dto.BrandDTO;
import com.sonar.PhoneShop.entity.Brand;

public class Mapper {
    //Convert BrandDTO to Brand Entity
    public static Brand toEntity(BrandDTO brandDTO){
        Brand brand = new Brand();
        brand.setName(brandDTO.getName());

        return brand;
    }
}
