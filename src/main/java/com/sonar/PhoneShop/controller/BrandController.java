package com.sonar.PhoneShop.controller;

import com.sonar.PhoneShop.dto.BrandDTO;
import com.sonar.PhoneShop.entity.Brand;
import com.sonar.PhoneShop.mapper.BrandMapper;
import com.sonar.PhoneShop.service.BrandService;
import com.sonar.PhoneShop.util.Mapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("brands")
public class BrandController {

    @Autowired
    private BrandService brandService;

    @RequestMapping(method = RequestMethod.POST)
    public ResponseEntity<?> create(@RequestBody BrandDTO brandDTO){
//        Brand brand = Mapper.toEntity(brandDTO);
        Brand brand = BrandMapper.INSTANCE.toBrand(brandDTO); //Use Map struct
        brand = brandService.create(brand);
        return  ResponseEntity.ok(brand);
    }

    @GetMapping("{id}")
    public ResponseEntity<?> getById(@PathVariable("id") Integer brandId){
        Brand brand = brandService.getById(brandId);
        return ResponseEntity.ok(BrandMapper.INSTANCE.toBrandDTO(brand));
    }

    @PutMapping("{id}")
    public ResponseEntity<?> updateById(@PathVariable("id") Integer brandId,@RequestBody BrandDTO brandDTO){
         Brand updateBrand =  brandService.updateById(brandId,brandDTO);
        return ResponseEntity.ok(BrandMapper.INSTANCE.toBrandDTO(updateBrand));
    }

}
