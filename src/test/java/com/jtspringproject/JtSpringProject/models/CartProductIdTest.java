package com.jtspringproject.JtSpringProject.models;

.jtspringproject.JtSpringProject.models;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.when;

import java.util.Objects;

@ExtendWith(MockitoExtension.class)
public class CartProductIdTest {

    @Mock
    private CartProductId cartProductId;

    @BeforeEach
    void setup() {
        cartProductId = new CartProductId();
    }

    @Test
    void testConstructorWithValidValues() {
        CartProductId cartProductId = new CartProductId(1, 2);
        assertThat(cartProductId.getCartId()).isEqualTo(1);
        assertThat(cartProductId.getProductId()).isEqualTo(2);
    }

    @Test
    void testConstructorWithNullValues() {
        CartProductId cartProductId = new CartProductId(null, null);
        assertThat(cartProductId.getCartId()).isNull();
        assertThat(cartProductId.getProductId()).isNull();
    }

    @Test
    void testGetCartId() {
        cartProductId.setCartId(1);
        assertThat(cartProductId.getCartId()).isEqualTo(1);
    }

    @Test
    void testSetCartId() {
        cartProductId.setCartId(1);
        assertThat(cartProductId.getCartId()).isEqualTo(1);
    }

    @Test
    void testGetProductId() {
        cartProductId.setProductId(1);
        assertThat(cartProductId.getProductId()).isEqualTo(1);
    }

    @Test
    void testSetProductId() {
        cartProductId.setProductId(1);
        assertThat(cartProductId.getProductId()).isEqualTo(1);
    }

    @Test
    void testEquals() {
        CartProductId cartProductId1 = new CartProductId(1, 2);
        CartProductId cartProductId2 = new CartProductId(1, 2);
        assertThat(cartProductId1.equals(cartProductId2)).isTrue();
    }

    @Test
    void testEqualsWithDifferentObjects() {
        CartProductId cartProductId1 = new CartProductId(1, 2);
        CartProductId cartProductId2 = new CartProductId(3, 4);
        assertThat(cartProductId1.equals(cartProductId2)).isFalse();
    }

    @Test
    void testHashCode() {
        CartProductId cartProductId = new CartProductId(1, 2);
        assertThat(cartProductId.hashCode()).isEqualTo(Objects.hash(1, 2));
    }

    @Test
    void testHashCodeWithDifferentObjects() {
        CartProductId cartProductId1 = new CartProductId(1, 2);
        CartProductId cartProductId2 = new CartProductId(3, 4);
        assertThat(cartProductId1.hashCode()).isNotEqualTo(cartProductId2.hashCode());
    }

    @Test
    void testEqualsWithNull() {
        CartProductId cartProductId = new CartProductId(1, 2);
        assertThat(cartProductId.equals(null)).isFalse();
    }

    @Test
    void testEqualsWithDifferentClass() {
        CartProductId cartProductId = new CartProductId(1, 2);
        assertThat(cartProductId.equals("")).isFalse();
    }
}