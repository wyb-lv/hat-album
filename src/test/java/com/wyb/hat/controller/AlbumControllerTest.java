package com.wyb.hat.controller;

import com.wyb.hat.entity.Album;
import com.wyb.hat.entity.Category;
import com.wyb.hat.service.AlbumService;
import com.wyb.hat.service.CategoryService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(AlbumController.class)
class AlbumControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private AlbumService albumService;

    @MockBean
    private CategoryService categoryService;

    private Category testCategory;
    private Album testAlbum;
    private List<Category> categories;

    @BeforeEach
    void setUp() {
        testCategory = new Category("Test Category", "Test Description");
        testCategory.setId(1L);

        testAlbum = new Album();
        testAlbum.setId("TEST01");
        testAlbum.setName("Test Album");
        testAlbum.setYear(2023);
        testAlbum.setPrice(100.0);
        testAlbum.setDescription("Test Description");
        testAlbum.setCategory(testCategory);

        categories = Arrays.asList(testCategory);
    }

    @Test
    void testShowAlbum() throws Exception {
        when(albumService.getAllAlbum()).thenReturn(Arrays.asList(testAlbum));

        mockMvc.perform(get("/album"))
                .andExpect(status().isOk())
                .andExpect(view().name("albums"))
                .andExpect(model().attributeExists("albums"));

        verify(albumService).getAllAlbum();
    }

    @Test
    void testCreateAlbumForm() throws Exception {
        when(categoryService.getAllCategories()).thenReturn(categories);

        mockMvc.perform(get("/album/new"))
                .andExpect(status().isOk())
                .andExpect(view().name("album-form"))
                .andExpect(model().attributeExists("selectedOne"))
                .andExpect(model().attributeExists("cates"));

        verify(categoryService).getAllCategories();
    }

    @Test
    void testEditAlbumForm() throws Exception {
        when(albumService.getAlbumByID("TEST01")).thenReturn(testAlbum);
        when(categoryService.getAllCategories()).thenReturn(categories);

        mockMvc.perform(get("/album/edit/TEST01"))
                .andExpect(status().isOk())
                .andExpect(view().name("album-form"))
                .andExpect(model().attributeExists("selectedOne"))
                .andExpect(model().attributeExists("cates"));

        verify(albumService).getAlbumByID("TEST01");
        verify(categoryService).getAllCategories();
    }

    @Test
    void testSaveAlbumSuccess() throws Exception {
        when(categoryService.getAllCategories()).thenReturn(categories);
        when(albumService.getAlbumByID("TEST01")).thenReturn(null); // New album
        when(albumService.existsAlbum("TEST01")).thenReturn(false);

        mockMvc.perform(post("/album/save")
                .param("id", "TEST01")
                .param("name", "Valid Album Name")
                .param("year", "2023")
                .param("price", "100.0")
                .param("description", "Test Description")
                .param("category.id", "1"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/album"));

        verify(albumService).saveAlbum(any(Album.class));
    }

    @Test
    void testSaveAlbumWithValidationErrors() throws Exception {
        when(categoryService.getAllCategories()).thenReturn(categories);

        mockMvc.perform(post("/album/save")
                .param("id", "") // Empty ID should cause validation error
                .param("name", "ab") // Too short name
                .param("year", "1800") // Invalid year
                .param("price", "-10") // Negative price
                .param("description", "Test Description"))
                .andExpect(status().isOk())
                .andExpect(view().name("album-form"))
                .andExpect(model().attributeExists("cates"));

        verify(albumService, never()).saveAlbum(any(Album.class));
    }

    @Test
    void testSaveAlbumWithDuplicateId() throws Exception {
        when(categoryService.getAllCategories()).thenReturn(categories);
        when(albumService.getAlbumByID("TEST01")).thenReturn(null); // New album
        when(albumService.existsAlbum("TEST01")).thenReturn(true); // Duplicate ID

        mockMvc.perform(post("/album/save")
                .param("id", "TEST01")
                .param("name", "Valid Album Name")
                .param("year", "2023")
                .param("price", "100.0")
                .param("description", "Test Description")
                .param("category.id", "1"))
                .andExpect(status().isOk())
                .andExpect(view().name("album-form"))
                .andExpect(model().attributeExists("duplicated"))
                .andExpect(model().attributeExists("cates"));

        verify(albumService, never()).saveAlbum(any(Album.class));
    }

    @Test
    void testDeleteAlbum() throws Exception {
        when(albumService.getAlbumByID("TEST01")).thenReturn(testAlbum);

        mockMvc.perform(get("/album/delete/TEST01"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/album"));

        verify(albumService).getAlbumByID("TEST01");
        verify(albumService).deleteAlbum(testAlbum);
    }
}
