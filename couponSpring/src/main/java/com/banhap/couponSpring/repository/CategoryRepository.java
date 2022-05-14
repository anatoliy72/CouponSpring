package com.banhap.couponSpring.repository;

import com.banhap.couponSpring.beans.Category.Categories;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;



@Repository
public interface CategoryRepository extends JpaRepository<Categories,Integer> {

}
