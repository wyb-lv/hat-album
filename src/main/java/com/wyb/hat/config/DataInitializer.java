package com.wyb.hat.config;

//Tạo duy nhất 1 lần khi tomcat được chạy, là IoC Containwr tự chạy, dùng để tạo table, tạo sẵn data trong table

import com.wyb.hat.entity.Album;
import com.wyb.hat.entity.Category;
import com.wyb.hat.service.AlbumService;
import com.wyb.hat.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component //Phải là bean mới đc gọi
public class DataInitializer implements CommandLineRunner {

    //Gọi service giúp tạo table + chèn data
    @Autowired
    private CategoryService categoryService;

    @Autowired
    private AlbumService albumService;

    @Override
    public void run(String... args) throws Exception {
        //Tạo table 1 trước, n sau do fk tham chiếu khóa chính
        Category ballad = new Category("Ballad", "Giai điệu chậm, nhẹ nhàng, lời ca sâu lắng, thường nói về tình yêu và cảm xúc");

        Category rnb = new Category("RnB", "Nhịp điệu rõ, luyến láy mềm mại, pha trộn giữa pop và soul");

        Category acoustic = new Category("Acoustic/Alternative", "hạc mộc, dùng guitar/piano, mang tính cá nhân, sáng tạo và phá cách");

        //Lưu xuống table cate
        categoryService.saveCategory(ballad);
        categoryService.saveCategory(rnb);
        categoryService.saveCategory(acoustic);

        Album sar = new Album("SAR","Sketch The Rose", 2025 ,1_220_000,"SKETCH A ROSE” là dự án album phòng thu thứ 12 của ca sĩ Hà Anh Tuấn, được chấp bút bởi nhiều nhạc sĩ trẻ tài năng tại Việt Nam, cùng sự đồng hành đầy vinh dự của nhà sản xuất - huyền thoại dương cầm Yiruma.");

        Album ctrr = new Album("TGH","Chân Trời Rực Rỡ",2023,1_400_000,"Chân trời rực rỡ là dự án album phòng thu thứ 08 của ca sĩ Hà Anh Tuấn, hợp tác cùng Huyền thoại âm nhạc KITARO và Nhạc sĩ Võ Thiện Thanh.");

        Album sr = new Album("RS","Streets Rhythm",2010, 400_000,"Album được phát triển từ chất RnB thành thị (Urban RnB) kết hợp với sự ngẫu hứng của Funky để truyền tải những thông điệp cuộc sống thời sự hiện đại.");

        Album cafe = new Album("Cafe", "Cafe Sáng", 2007, 300000,"CD gồm 9 ca khúc do nhạc sĩ Võ Thiện Thanh và Hồ Hoài Anh sáng tác, tràn ngập âm hưởng R&B. Các ca khúc được đầu tư rất kỹ về công đoạn sáng tác và phối khí.");

        //Add cate vào album
        ballad.addAlbum(sar);
        ballad.addAlbum(ctrr);
        rnb.addAlbum(sr);
        rnb.addAlbum(cafe);

        //save xuống db
        albumService.saveAlbum(sar);
        albumService.saveAlbum(ctrr);
        albumService.saveAlbum(sr);
        albumService.saveAlbum(cafe);
    }
}
