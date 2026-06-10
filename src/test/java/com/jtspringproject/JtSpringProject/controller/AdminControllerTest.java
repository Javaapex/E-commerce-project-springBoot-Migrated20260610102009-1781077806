package com.jtspringproject.JtSpringProject.controller;

.jtspringproject.JtSpringProject.controller;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.model;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

@ExtendWith(MockitoExtension.class)
public class AdminControllerTest {

    @Mock
    private userService userService;

    @Mock
    private categoryService categoryService;

    @Mock
    private productService productService;

    @InjectMocks
    private AdminController adminController;

    private MockMvc mockMvc;

    @BeforeEach
    public void setup() {
        mockMvc = MockMvcBuilders.standaloneSetup(adminController).build();
    }

    @Test
    public void testIndex() throws Exception {
        when(userService.getUserByUsername(any())).thenReturn(new User());
        mockMvc.perform(get("/admin/index"))
                .andExpect(status().isOk())
                .andExpect(view().name("index"));
    }

    @Test
    public void testAdminLogin() throws Exception {
        mockMvc.perform(get("/admin/login"))
                .andExpect(status().isOk())
                .andExpect(view().name("adminlogin"));
    }

    @Test
    public void testAdminHome() throws Exception {
        when(userService.getUserByUsername(any())).thenReturn(new User());
        mockMvc.perform(get("/admin"))
                .andExpect(status().isOk())
                .andExpect(view().name("adminHome"));
    }

    @Test
    public void testGetCategories() throws Exception {
        when(categoryService.getCategories()).thenReturn(List.of(new Category()));
        mockMvc.perform(get("/admin/categories"))
                .andExpect(status().isOk())
                .andExpect(model().attribute("categories", List.of(new Category())));
    }

    @Test
    public void testAddCategory() throws Exception {
        mockMvc.perform(post("/admin/categories")
                .param("categoryname", "Test Category"))
                .andExpect(status().isFound())
                .andExpect(redirectedUrl("/admin/categories"));
    }

    @Test
    public void testDeleteCategory() throws Exception {
        mockMvc.perform(post("/admin/categories/delete")
                .param("id", "1"))
                .andExpect(status().isFound())
                .andExpect(redirectedUrl("/admin/categories"));
    }

    @Test
    public void testUpdateCategory() throws Exception {
        mockMvc.perform(post("/admin/categories/update")
                .param("categoryid", "1")
                .param("categoryname", "Test Category"))
                .andExpect(status().isFound())
                .andExpect(redirectedUrl("/admin/categories"));
    }

    @Test
    public void testGetProducts() throws Exception {
        when(productService.getProducts()).thenReturn(List.of(new Product()));
        mockMvc.perform(get("/admin/products"))
                .andExpect(status().isOk())
                .andExpect(model().attribute("products", List.of(new Product())));
    }

    @Test
    public void testAddProduct() throws Exception {
        mockMvc.perform(post("/admin/products/add")
                .param("name", "Test Product")
                .param("categoryid", "1")
                .param("price", "10")
                .param("weight", "1")
                .param("quantity", "1")
                .param("description", "Test Description")
                .param("productImage", "Test Image"))
                .andExpect(status().isFound())
                .andExpect(redirectedUrl("/admin/products"));
    }

    @Test
    public void testUpdateProduct() throws Exception {
        mockMvc.perform(post("/admin/products/update/1")
                .param("name", "Test Product")
                .param("categoryid", "1")
                .param("price", "10")
                .param("weight", "1")
                .param("quantity", "1")
                .param("description", "Test Description")
                .param("productImage", "Test Image"))
                .andExpect(status().isFound())
                .andExpect(redirectedUrl("/admin/products"));
    }

    @Test
    public void testRemoveProduct() throws Exception {
        mockMvc.perform(post("/admin/products/delete")
                .param("id", "1"))
                .andExpect(status().isFound())
                .andExpect(redirectedUrl("/admin/products"));
    }

    @Test
    public void testGetCustomerDetail() throws Exception {
        when(userService.getUsers()).thenReturn(List.of(new User()));
        mockMvc.perform(get("/admin/customers"))
                .andExpect(status().isOk())
                .andExpect(model().attribute("customers", List.of(new User())));
    }

    @Test
    public void testProfileDisplay() throws Exception {
        when(userService.getUserByUsername(any())).thenReturn(new User());
        mockMvc.perform(get("/admin/profileDisplay"))
                .andExpect(status().isOk())
                .andExpect(view().name("updateProfile"));
    }

    @Test
    public void testUpdateUserProfile() throws Exception {
        mockMvc.perform(post("/admin/updateuser")
                .param("userid", "1")
                .param("username", "Test User")
                .param("email", "test@example.com")
                .param("password", "Test Password")
                .param("address", "Test Address"))
                .andExpect(status().isFound())
                .andExpect(redirectedUrl("/admin/index"));
    }
}