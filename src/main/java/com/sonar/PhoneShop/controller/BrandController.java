package com.sonar.PhoneShop.controller;

import com.sonar.PhoneShop.dto.BrandDTO;
import com.sonar.PhoneShop.entity.Brand;
import com.sonar.PhoneShop.service.BrandService;
import com.sonar.PhoneShop.util.Mapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("brands")
public class BrandController {

    @Autowired
    private BrandService brandService;

    @RequestMapping(method = RequestMethod.POST)
    public ResponseEntity<?> create(@RequestBody BrandDTO brandDTO){
        Brand brand = Mapper.toEntity(brandDTO);
        brand = brandService.create(brand);
        return  ResponseEntity.ok(brand);
    }

}
