package com.jtspringproject.JtSpringProject.dao;

.jtspringproject.JtSpringProject.dao;

import com.jtspringproject.JtSpringProject.models.Category;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class categoryDaoTest {

    @Mock
    private SessionFactory sessionFactory;

    @Mock
    private Session session;

    @InjectMocks
    private categoryDao categoryDao;

    @BeforeEach
    public void setup() {
        when(sessionFactory.getCurrentSession()).thenReturn(session);
    }

    @Test
    public void testAddCategory() {
        // Test happy path
        String name = "Test Category";
        Category category = categoryDao.addCategory(name);
        assertEquals(name, category.getName());

        // Test null name
        assertThrows(NullPointerException.class, () -> categoryDao.addCategory(null));

        // Test empty name
        assertThrows(NullPointerException.class, () -> categoryDao.addCategory(""));
    }

    @Test
    public void testGetCategories() {
        // Test happy path
        List<Category> categories = new ArrayList<>();
        when(session.createQuery("from CATEGORY", Category.class).list()).thenReturn(categories);
        List<Category> result = categoryDao.getCategories();
        assertEquals(categories, result);

        // Test empty list
        when(session.createQuery("from CATEGORY", Category.class).list()).thenReturn(new ArrayList<>());
        result = categoryDao.getCategories();
        assertEquals(new ArrayList<>(), result);
    }

    @Test
    public void testDeleteCategory() {
        // Test happy path
        int id = 1;
        when(session.get(Category.class, id)).thenReturn(new Category());
        when(session.delete(any(Category.class))).thenReturn(true);
        boolean result = categoryDao.deleteCategory(id);
        assertEquals(true, result);

        // Test null category
        when(session.get(Category.class, id)).thenReturn(null);
        result = categoryDao.deleteCategory(id);
        assertEquals(false, result);

        // Test delete exception
        when(session.delete(any(Category.class))).thenThrow(new RuntimeException());
        result = categoryDao.deleteCategory(id);
        assertEquals(false, result);
    }

    @Test
    public void testUpdateCategory() {
        // Test happy path
        int id = 1;
        String name = "Test Category";
        Category category = new Category();
        when(session.get(Category.class, id)).thenReturn(category);
        category.setName(name);
        when(session.update(any(Category.class))).thenReturn(category);
        Category result = categoryDao.updateCategory(id, name);
        assertEquals(name, result.getName());

        // Test null category
        when(session.get(Category.class, id)).thenReturn(null);
        result = categoryDao.updateCategory(id, name);
        assertEquals(null, result);

        // Test update exception
        when(session.update(any(Category.class))).thenThrow(new RuntimeException());
        result = categoryDao.updateCategory(id, name);
        assertEquals(null, result);
    }

    @Test
    public void testGetCategory() {
        // Test happy path
        int id = 1;
        Category category = new Category();
        when(session.get(Category.class, id)).thenReturn(category);
        Category result = categoryDao.getCategory(id);
        assertEquals(category, result);

        // Test null category
        when(session.get(Category.class, id)).thenReturn(null);
        result = categoryDao.getCategory(id);
        assertEquals(null, result);
    }
}