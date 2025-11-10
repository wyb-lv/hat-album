package com.wyb.hat.service;

import com.wyb.hat.entity.Album;
import com.wyb.hat.repository.AlbumRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AlbumService {

    @Autowired
    private AlbumRepo albumRepo;
    public AlbumService(AlbumRepo albumRepo) {
        this.albumRepo = albumRepo;
    }

    public List<Album> getAllAlbum(){
        return albumRepo.findAll();
    }

    public void saveAlbum(Album album){
        albumRepo.save(album);
    }

    public Album getAlbumByID(String id){
        return albumRepo.findById(id).orElse(null); //hàm tự sinh
    }

    //edit 1 album, phải get đc album này về model của album-forms
    public void deleteAlbum(Album album){
        albumRepo.delete(album);
    }

    public boolean existsAlbum(String id) {
        return albumRepo.existsById(id);
    }


}
