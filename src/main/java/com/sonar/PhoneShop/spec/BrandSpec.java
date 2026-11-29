package com.sonar.PhoneShop.spec;

import com.sonar.PhoneShop.entity.Brand;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import lombok.Data;
import org.jspecify.annotations.Nullable;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;

@Data
public class BrandSpec implements Specification<Brand> {
    private final BrandFilter brandFilter;

    @Override
    public @Nullable Predicate toPredicate(Root<Brand> brand, CriteriaQuery<?> query, CriteriaBuilder criteriaBuilder) {

        List<Predicate> predicates = new ArrayList<>();

        if(brandFilter.getName() != null){
            Predicate name = criteriaBuilder.like(criteriaBuilder.upper(brand.get("name")), "%"+brandFilter.getName().toUpperCase()+"%");
            predicates.add(name);
        }

        if(brandFilter.getId() != null){
            Predicate id = brand.get("id").in(brandFilter.getId());
            predicates.add(id);
        }

        return criteriaBuilder.and(predicates.toArray(Predicate[]::new));
    }
}
