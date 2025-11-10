package com.wyb.hat.service;

import com.wyb.hat.entity.Category;
import com.wyb.hat.repository.CategoryRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {

    //GUi/Controller -> Service -> Repo  -> Spring JPA/Hibernate -> JDBC Driver -> Table
    //Service CRUD table trong RAM
    //Khai báo, new Repo, gọi hàm
    //Do Repo là interface nên nhờ IoC Container inject vào service
    //Phải là bean

    @Autowired //có hàm tự sinh cho hàm CRUD category - query methods
    private CategoryRepo categoryRepo;

    //Không cần autowired nếu class chỉ có 1 constructor có tham số
    public CategoryService(CategoryRepo categoryRepo) {
        this.categoryRepo = categoryRepo;
    }

    public void saveCategory(Category category){
        categoryRepo.save(category);
    }

    public List<Category> getAllCategories(){
        return categoryRepo.findAll(); //Hàm tự sinh
    }

    public Category getCategoryById(Long id) {
        return categoryRepo.findById(id).get();
    }

}
