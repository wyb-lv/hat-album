package com.wyb.hat.controller;

import com.wyb.hat.entity.Album;
import com.wyb.hat.service.AlbumService;
import com.wyb.hat.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

@Controller //Hứng url từ các trình duyệt (GET.POST), hứng data gửi cho server
                // Gọi hàm xử lý
                //Return ra web
public class AlbumController {

    //inject album service vào
    @Autowired
    private AlbumService albumService; //IoC Container new

    @Autowired
    private CategoryService categoryService;

    @GetMapping("/album")
    public String showAlbum(Model model){ //thùng chứa info container

        //Gửi ds vào view
        model.addAttribute("albums",albumService.getAllAlbum());

        return "albums"; //là view
    }

    @GetMapping("/album/edit/{id}")
    public String editAlbum(Model model, @PathVariable("id") String id){
        model.addAttribute("selectedOne",albumService.getAlbumByID(id));
        //gửi danh sách Category để dổ danh sách Category
        model.addAttribute("cates", categoryService.getAllCategories());
        return "album-form";
    }

    @GetMapping("/album/new")
    public String createAlbum(Model model){
        model.addAttribute("selectedOne",new Album());
        model.addAttribute("cates", categoryService.getAllCategories());
        return "album-form";
    }

    @PostMapping("/album/save")
    //Phải lấy data từ màn hình form trả về db
    //1: dùng requestparam từng att
    //2: Dùng object binding, toàn bộ form thành 1 obj đảy lên db, cần 1 tham số album l đủ
    //Dùng model attribute("") Album alvum
    //Biến selectedOne nằm ở Tag<Form>
    //Chặn đầu đuôi quá trình binhding data từ form lên obj
    //Bean Validation chỉ đc sử dụng qua cở chế binding obj từ form html lên controller, dùng cách 1 thì không làm được
    //Chặn đầu qua @Valid dể kích hoạt việc kiểm soát từng field đc gán giá trị có bị lỗi hay không
    //Có lỗi thi ghi vi phạm qua BindingResult
    //BindingResult tự đc add vào thùng model trở lại form
    public String saveAlbum(@Valid @ModelAttribute("selectedOne") Album album, BindingResult result, Model model) {
        //save xong trả về trang products, show danh sách có sản phẩm mới, hoặc sản phẩm cũ đã đc cập nhật!!!

        //NẾU CÓ LỖI NHẬP TRONG QUÁ TRÌNH BINDING, THÌ VÒNG LẠI MÀN HÌNH NHẬP
        if (result.hasErrors()) {
            //gởi thêm cates khi ở màn hình show error
            model.addAttribute("cates", categoryService.getAllCategories());
            return "album-form";  //đã gửi kèm biên bản result sang form
        }

        // Check for duplicate ID when creating new album
        if (album.getId() != null && !album.getId().trim().isEmpty()) {
            // Check if this is a new album (not an edit) by seeing if the album exists
            Album existingAlbum = albumService.getAlbumByID(album.getId());
            if (existingAlbum != null) {
                // This is an edit operation, proceed normally
            } else {
                // This is a new album, check for duplicate ID
                if (albumService.existsAlbum(album.getId())) {
                    //trùng key rồi, ko save đc, phải chửi, vòng lại màn hình nhập
                    model.addAttribute("cates", categoryService.getAllCategories());
                    model.addAttribute("duplicated", "Duplicated Id. Input another one!");
                    return "album-form";
                }
            }
        } else {
            // ID is required
            model.addAttribute("cates", categoryService.getAllCategories());
            model.addAttribute("idRequired", "Album ID is required!");
            return "album-form";
        }

        try {
            //nhờ Service save: key mới thì là insert, key cũ thì là update, tự Hibernate nó tính cho mình qua thằng Repo
            albumService.saveAlbum(album);
            //return "products";  //bị url CŨ VẪN CÒN /save, F5 RESUBMISSION
            return "redirect:/album";  //GỌI LẠI HÀM SHOWLIST() Ở TRÊN
            //REDIRECT: BẮT TRÌNH DUYỆT GỌI URL KHÁC
            // /save bị thay bằng  /products, F5 KO SỢ
        } catch (Exception e) {
            // Handle any database or other errors
            model.addAttribute("cates", categoryService.getAllCategories());
            model.addAttribute("saveError", "Error saving album: " + e.getMessage());
            return "album-form";
        }
    }

    @GetMapping("/album/delete/{id}")
    public String deleteAlbum(@PathVariable("id") String id){
        albumService.deleteAlbum(albumService.getAlbumByID(id));
        return "redirect:/album";
    }
}