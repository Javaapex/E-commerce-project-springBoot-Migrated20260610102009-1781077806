package com.jtspringproject.JtSpringProject.models;

.jtspringproject.JtSpringProject.models;

import com.jtspringproject.JtSpringProject.models.Category;
import com.jtspringproject.JtSpringProject.models.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class ProductTest {

    @Mock
    private Category category;

    @Mock
    private User customer;

    @InjectMocks
    private Product product;

    @BeforeEach
    void setup() {
        product = new Product();
    }

    @Test
    void testGetId() {
        product.setId(1);
        assertEquals(1, product.getId());
    }

    @Test
    void testSetId() {
        product.setId(1);
        assertEquals(1, product.getId());
    }

    @Test
    void testGetName() {
        product.setName("Test Product");
        assertEquals("Test Product", product.getName());
    }

    @Test
    void testSetName() {
        product.setName("Test Product");
        assertEquals("Test Product", product.getName());
    }

    @Test
    void testGetImage() {
        product.setImage("Test Image");
        assertEquals("Test Image", product.getImage());
    }

    @Test
    void testSetImage() {
        product.setImage("Test Image");
        assertEquals("Test Image", product.getImage());
    }

    @Test
    void testGetCategory() {
        product.setCategory(category);
        assertEquals(category, product.getCategory());
    }

    @Test
    void testSetCategory() {
        product.setCategory(category);
        assertEquals(category, product.getCategory());
    }

    @Test
    void testGetQuantity() {
        product.setQuantity(10);
        assertEquals(10, product.getQuantity());
    }

    @Test
    void testSetQuantity() {
        product.setQuantity(10);
        assertEquals(10, product.getQuantity());
    }

    @Test
    void testGetPrice() {
        product.setPrice(10);
        assertEquals(10, product.getPrice());
    }

    @Test
    void testSetPrice() {
        product.setPrice(10);
        assertEquals(10, product.getPrice());
    }

    @Test
    void testGetWeight() {
        product.setWeight(10);
        assertEquals(10, product.getWeight());
    }

    @Test
    void testSetWeight() {
        product.setWeight(10);
        assertEquals(10, product.getWeight());
    }

    @Test
    void testGetDescription() {
        product.setDescription("Test Description");
        assertEquals("Test Description", product.getDescription());
    }

    @Test
    void testSetDescription() {
        product.setDescription("Test Description");
        assertEquals("Test Description", product.getDescription());
    }

    @Test
    void testGetCustomer() {
        product.setCustomer(customer);
        assertEquals(customer, product.getCustomer());
    }

    @Test
    void testSetCustomer() {
        product.setCustomer(customer);
        assertEquals(customer, product.getCustomer());
    }

    @Test
    void testSetCustomerNull() {
        assertThrows(NullPointerException.class, () -> product.setCustomer(null));
    }
}