package com.wyb.hat.repository;

import com.wyb.hat.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

//Spring Data > Spring JPA, Hibernate
public interface CategoryRepo extends JpaRepository<Category,Long> {
    //Cần 2 thông số:
    //Tên entity class, tương lai là table nào
    //Cột key là kiểu Data

    public List<Category> findCategoriesByNameContainingIgnoreCase(String name);

    Optional<Category> findById(Long id);
}
