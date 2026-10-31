package com.sonar.PhoneShop.service;

import com.sonar.PhoneShop.dto.BrandDTO;
import com.sonar.PhoneShop.entity.Brand;

public interface BrandService  {
    Brand create(Brand brand);

    Brand getById(Integer id);
    Brand updateById(Integer id, BrandDTO brandUpdate);
}
