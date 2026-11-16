package com.sonar.PhoneShop.service;

import com.sonar.PhoneShop.dto.BrandDTO;
import com.sonar.PhoneShop.entity.Brand;

import java.util.List;

public interface BrandService  {
    Brand create(Brand brand);

    Brand getById(Integer id);
    Brand updateById(Integer id, BrandDTO brandUpdate);
    List<Brand>  getBrands();
    List<Brand> getBrands(String name);
    void deleteById(Integer id);
}
