package com.wyb.hat.repository;

import com.wyb.hat.entity.Album;
import com.wyb.hat.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;


public interface AlbumRepo extends JpaRepository<Album,String> {
    //Kh cần viết các hàm product vì ta xài dervied query methods
    public List<Category> findCategoriesByNameContainingIgnoreCase(String name);


}
