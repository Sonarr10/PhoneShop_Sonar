package com.sonar.PhoneShop.service.serviceimpl;

import com.sonar.PhoneShop.dto.BrandDTO;
import com.sonar.PhoneShop.entity.Brand;
import com.sonar.PhoneShop.exception.ResourceNotFoundException;
import com.sonar.PhoneShop.repository.BrandRepository;
import com.sonar.PhoneShop.service.BrandService;
import com.sonar.PhoneShop.spec.BrandFilter;
import com.sonar.PhoneShop.spec.BrandSpec;
import com.sonar.PhoneShop.util.PageUtil;
import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.HttpStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
//import org.springframework.web.client.HttpClientErrorException;


//import java.util.Optional;

@Service
public class BrandServiceImpl implements BrandService {

//    @Autowired
//    private BrandRepository brandRepository;

    private final BrandRepository brandRepository;

    public BrandServiceImpl(BrandRepository brandRepository){
        this.brandRepository = brandRepository;
    }

    @Override
    public Brand create(Brand brand) {
        return brandRepository.save(brand);
    }

    @Override
    public Brand getById(Integer id) {
//        Optional<Brand> brandOptional = brandRepository.findById(id);
        //Not Good Way
//        if(brandOptional.isPresent()){
//            return brandOptional.get();
//        }
//        throw new HttpClientErrorException(HttpStatus.NOT_FOUND,"Brand Not with id = "+ id +" not Found");
//        throw new HttpClientErrorException(HttpStatus.NOT_FOUND,String.format("Brand ID : %d Not Found!",id));

//        return brandRepository.findById(id).orElseThrow(() -> new HttpClientErrorException(HttpStatus.NOT_FOUND, String.format("Brand ID : %d Not Found",id)));
        return brandRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Brand",id));
    }

    @Override
    public Brand updateById(Integer id, BrandDTO brandUpdate) {
        Brand brand = getById(id);
        brand.setName(brandUpdate.getName());//@TODO Improve Update
        return brandRepository.save(brand);
    }

//    @Override
//    public List<Brand> getBrands() {
//        return brandRepository.findAll();
//    }
//
//    @Override
//    public List<Brand> getBrands(String name) {
////        return brandRepository.findByNameIgnoreCase(name);
//        return brandRepository.findByNameContainingIgnoreCase(name);
//    }

    @Override
    public Page<Brand> getBrands(Map<String,String> params){
        BrandFilter brandFilter = new BrandFilter();

        if(params.containsKey("name")){
           String name = params.get("name");
            brandFilter.setName(name);
        }

        if(params.containsKey("id")){
            String id = params.get("id");
            brandFilter.setId(Integer.parseInt(id));
        }
        BrandSpec brandSpec = new BrandSpec(brandFilter);

        int pageLimit = PageUtil.DEFAULT_PAGE_LIMIT;
        if(params.containsKey(PageUtil.PAGE_LIMIT)){
            pageLimit = Integer.parseInt(params.get(PageUtil.PAGE_LIMIT));
        }

        int pageNumber = PageUtil.DEFAULT_PAGE_NUMBER;
        if(params.containsKey(PageUtil.PAGE_NUMBER)){
            pageNumber = Integer.parseInt(params.get(PageUtil.PAGE_NUMBER));
        }

        Pageable pageable = PageUtil.getPageable(pageNumber,pageLimit);

        Page<Brand> page = brandRepository.findAll(brandSpec,pageable);
        return  page;
    }


    @Override
    public void deleteById(Integer id) {
        Brand getBrand = getById(id);
        if(getBrand != null){
            brandRepository.deleteById(id);
        }else {
            throw new ResourceNotFoundException("Brand",id);
        }
    }
}
