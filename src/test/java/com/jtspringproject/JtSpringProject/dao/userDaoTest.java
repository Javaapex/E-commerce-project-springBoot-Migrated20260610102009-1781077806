package com.jtspringproject.JtSpringProject.dao;

.jtspringproject.JtSpringProject.dao;

import com.jtspringproject.JtSpringProject.models.User;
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
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class userDaoTest {

    @Mock
    private SessionFactory sessionFactory;

    @Mock
    private Session session;

    @InjectMocks
    private userDao userDao;

    @BeforeEach
    public void setup() {
        when(sessionFactory.getCurrentSession()).thenReturn(session);
    }

    @Test
    public void testGetAllUser() {
        // Arrange
        List<User> users = new ArrayList<>();
        users.add(new User());
        users.add(new User());
        when(session.createQuery("from CUSTOMER", User.class).list()).thenReturn(users);

        // Act
        List<User> result = userDao.getAllUser();

        // Assert
        assertThat(result).isEqualTo(users);
        verify(session, times(1)).createQuery("from CUSTOMER", User.class);
    }

    @Test
    public void testGetAllUser_EmptyList() {
        // Arrange
        when(session.createQuery("from CUSTOMER", User.class).list()).thenReturn(new ArrayList<>());

        // Act
        List<User> result = userDao.getAllUser();

        // Assert
        assertThat(result).isEmpty();
        verify(session, times(1)).createQuery("from CUSTOMER", User.class);
    }

    @Test
    public void testSaveUser() {
        // Arrange
        User user = new User();
        when(session.saveOrUpdate(any(User.class))).thenReturn(user);

        // Act
        User result = userDao.saveUser(user);

        // Assert
        assertThat(result).isEqualTo(user);
        verify(session, times(1)).saveOrUpdate(user);
    }

    @Test
    public void testSaveUser_NullUser() {
        // Act and Assert
        assertThatThrownBy(() -> userDao.saveUser(null)).isInstanceOf(NullPointerException.class);
    }

    @Test
    public void testUserExists() {
        // Arrange
        when(session.createQuery("from CUSTOMER where username = :username", User.class).getResultList()).thenReturn(List.of(new User()));

        // Act
        boolean result = userDao.userExists("username");

        // Assert
        assertThat(result).isTrue();
        verify(session, times(1)).createQuery("from CUSTOMER where username = :username", User.class);
    }

    @Test
    public void testUserExists_EmptyList() {
        // Arrange
        when(session.createQuery("from CUSTOMER where username = :username", User.class).getResultList()).thenReturn(new ArrayList<>());

        // Act
        boolean result = userDao.userExists("username");

        // Assert
        assertThat(result).isFalse();
        verify(session, times(1)).createQuery("from CUSTOMER where username = :username", User.class);
    }

    @Test
    public void testUserExists_NullUsername() {
        // Act and Assert
        assertThatThrownBy(() -> userDao.userExists(null)).isInstanceOf(NullPointerException.class);
    }

    @Test
    public void testGetUserByUsername() {
        // Arrange
        User user = new User();
        when(session.createQuery("from CUSTOMER where username = :username", User.class).getSingleResult()).thenReturn(user);

        // Act
        User result = userDao.getUserByUsername("username");

        // Assert
        assertThat(result).isEqualTo(user);
        verify(session, times(1)).createQuery("from CUSTOMER where username = :username", User.class);
    }

    @Test
    public void testGetUserByUsername_NullUsername() {
        // Act and Assert
        assertThatThrownBy(() -> userDao.getUserByUsername(null)).isInstanceOf(NullPointerException.class);
    }

    @Test
    public void testGetUserByUsername_NoResult() {
        // Arrange
        when(session.createQuery("from CUSTOMER where username = :username", User.class).getSingleResult()).thenThrow(NoResultException.class);

        // Act and Assert
        assertThat(userDao.getUserByUsername("username")).isNull();
        verify(session, times(1)).createQuery("from CUSTOMER where username = :username", User.class);
    }

    @Test
    public void testGetUserById() {
        // Arrange
        User user = new User();
        when(session.get(User.class, 1)).thenReturn(user);

        // Act
        User result = userDao.getUserById(1);

        // Assert
        assertThat(result).isEqualTo(user);
        verify(session, times(1)).get(User.class, 1);
    }

    @Test
    public void testGetUserById_NullId() {
        // Act and Assert
        assertThatThrownBy(() -> userDao.getUserById(null)).isInstanceOf(NullPointerException.class);
    }

    @Test
    public void testGetUserById_NoResult() {
        // Arrange
        when(session.get(User.class, 1)).thenReturn(null);

        // Act
        User result = userDao.getUserById(1);

        // Assert
        assertThat(result).isNull();
        verify(session, times(1)).get(User.class, 1);
    }
}