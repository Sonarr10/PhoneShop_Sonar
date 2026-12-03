package com.sonar.PhoneShop.repository;

import com.sonar.PhoneShop.entity.Brand;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
public class BrandRepositoryTest {

    @Autowired
    private BrandRepository brandRepository;

    @Test
     void   testingFindByNameContainingIgnoreCase(){
        //Given
        Brand brand = new Brand();
        brand.setName("Apple");
        brandRepository.save(brand);

        //When
        List<Brand> brands = brandRepository.findByNameContainingIgnoreCase("a");


        //Then
        assertEquals(1, brands.size());
        assertEquals("Apple", brands.get(0).getName());
        assertEquals(1,brands.get(0).getId());
    }

}
