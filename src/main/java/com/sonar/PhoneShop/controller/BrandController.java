package com.sonar.PhoneShop.controller;

import com.sonar.PhoneShop.dto.BrandDTO;
import com.sonar.PhoneShop.dto.PageDTO;
import com.sonar.PhoneShop.entity.Brand;
import com.sonar.PhoneShop.mapper.BrandMapper;
import com.sonar.PhoneShop.service.BrandService;
import com.sonar.PhoneShop.util.Mapper;
import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.stream.Collector;
import java.util.stream.Collectors;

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
    //Version1
    /*
    @GetMapping
    public ResponseEntity<?> getBrands(){
        List<BrandDTO> allBrands =  brandService.getBrands().stream()
                .map(BrandMapper.INSTANCE::toBrandDTO)
                .toList();
        return ResponseEntity.ok(allBrands);
    }


    @GetMapping
    public ResponseEntity<?> getBrands(@RequestParam("name") String name){
        List<BrandDTO> allBrandsFilter = brandService.getBrands(name).stream()
                .map(BrandMapper.INSTANCE::toBrandDTO)
                .toList();
        return ResponseEntity.ok(allBrandsFilter);
    }

     */

//Version2
//    @GetMapping
//    public ResponseEntity<?> getBrands(@RequestParam(value = "name" ,required = false) String name){
//        List<Brand> brands;
//
//        if(name !=null && !name.trim().isEmpty()){
//            brands = brandService.getBrands(name);
//        }else {
//            brands = brandService.getBrands();
//        }
//
//        return ResponseEntity.ok(brands);
//    }

    //Version3
    @GetMapping
    public ResponseEntity<?> getBrands(@RequestParam Map<String,String> params){
        Page<Brand> brands = brandService.getBrands(params);

        PageDTO pageDTO = new PageDTO(brands);

        /*List<BrandDTO> allBrandsFilter = brandService.getBrands(params).stream()
                .map(BrandMapper.INSTANCE::toBrandDTO)
                .toList();*/
        return ResponseEntity.ok(pageDTO);
    }



    @DeleteMapping("{id}")
    public ResponseEntity<?> deleteBrand(@PathVariable("id") Integer brandId){
        brandService.deleteById(brandId);
        return ResponseEntity.ok("Brand Delete successfully.");
    }


}
