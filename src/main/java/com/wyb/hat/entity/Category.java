package com.wyb.hat.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@NoArgsConstructor
public class Category {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "ID")
    private Long id; //Key tự tăng phải là Long wrapper

    @Column(name = "Name", columnDefinition = "NVARCHAR(50)",nullable = false)
    private String name;

    @Column(name = "Description", columnDefinition = "NVARCHAR(100)")
    private String description;

    //1-N
    @OneToMany(mappedBy = "category", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Album> albums = new ArrayList<>();

    //Bổ sung album vào category/ cho album ra khỏi category
    public void addAlbum (Album album){
        albums.add(album);
        album.setCategory(this); //Lưu thông tin Category vào Album
    }

    public void removeAlbum (Album album){
        albums.remove(album);
        album.setCategory(null);
    }

    public Category(String name, String description) {
        this.name = name;
        this.description = description;
    }

    public Long getId() {return id;}

    public void setId(Long id) {this.id = id;}

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public String toString() {
        return "Category{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", description='" + description + '\'' +
                '}';
    }
}
