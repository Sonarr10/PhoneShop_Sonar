package com.sonar.PhoneShop.serviceimpl;

import com.sonar.PhoneShop.entity.Brand;
import com.sonar.PhoneShop.repository.BrandRepository;
import com.sonar.PhoneShop.service.BrandService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BrandServiceImpl implements BrandService {
    @Autowired
    private BrandRepository brandRepository;

    @Override
    public Brand create(Brand brand) {
        return brandRepository.save(brand);
    }
}
