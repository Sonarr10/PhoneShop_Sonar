package com.sonar.PhoneShop.service;

import com.sonar.PhoneShop.dto.BrandDTO;
import com.sonar.PhoneShop.entity.Brand;

import java.util.List;
import java.util.Map;

public interface BrandService  {
    Brand create(Brand brand);

    Brand getById(Integer id);
    Brand updateById(Integer id, BrandDTO brandUpdate);
    //List<Brand>  getBrands();
    //List<Brand> getBrands(String name);

    List<Brand> getBrands(Map<String,String> params);
    void deleteById(Integer id);
}
