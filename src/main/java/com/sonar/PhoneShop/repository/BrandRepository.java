package com.sonar.PhoneShop.repository;

import com.sonar.PhoneShop.entity.Brand;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BrandRepository extends JpaRepository<Brand, Integer> {
    //    List<Brand> findByNameIgnoreCase(String name);
    List<Brand> findByNameContainingIgnoreCase(String name);
}
