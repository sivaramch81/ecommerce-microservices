package com.ecommerce.product.service;

import com.ecommerce.product.model.Product;
import com.ecommerce.product.repository.ProductRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {
    
    @Mock
    private ProductRepository productRepository;
    
    @InjectMocks
    private ProductService productService;
    
    private Product testProduct;
    
    @BeforeEach
    void setUp() {
        testProduct = new Product();
        testProduct.setId("1");
        testProduct.setName("Laptop");
        testProduct.setDescription("Gaming Laptop");
        testProduct.setPrice(new BigDecimal("999.99"));
        testProduct.setStock(10);
        testProduct.setCategory("Electronics");
    }
    
    @Test
    void shouldGetAllProducts() {
        // Given
        List<Product> products = Arrays.asList(testProduct);
        when(productRepository.findAll()).thenReturn(products);
        
        // When
        List<Product> result = productService.getAllProducts();
        
        // Then
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("Laptop", result.get(0).getName());
        verify(productRepository, times(1)).findAll();
    }
    
    @Test
    void shouldGetProductById() {
        // Given
        when(productRepository.findById("1")).thenReturn(Optional.of(testProduct));
        
        // When
        Optional<Product> result = productService.getProductById("1");
        
        // Then
        assertTrue(result.isPresent());
        assertEquals("Laptop", result.get().getName());
        verify(productRepository, times(1)).findById("1");
    }
    
    @Test
    void shouldCreateProduct() {
        // Given
        when(productRepository.save(any(Product.class))).thenReturn(testProduct);
        
        // When
        Product result = productService.createProduct(testProduct);
        
        // Then
        assertNotNull(result);
        assertEquals("Laptop", result.getName());
        assertEquals(new BigDecimal("999.99"), result.getPrice());
        verify(productRepository, times(1)).save(testProduct);
    }
    
    @Test
    void shouldUpdateProduct() {
        // Given
        Product updatedProduct = new Product();
        updatedProduct.setName("Updated Laptop");
        updatedProduct.setPrice(new BigDecimal("1099.99"));
        
        when(productRepository.findById("1")).thenReturn(Optional.of(testProduct));
        when(productRepository.save(any(Product.class))).thenReturn(testProduct);
        
        // When
        Product result = productService.updateProduct("1", updatedProduct);
        
        // Then
        assertNotNull(result);
        verify(productRepository, times(1)).findById("1");
        verify(productRepository, times(1)).save(any(Product.class));
    }
    
    @Test
    void shouldDeleteProduct() {
        // Given
        doNothing().when(productRepository).deleteById("1");
        
        // When
        productService.deleteProduct("1");
        
        // Then
        verify(productRepository, times(1)).deleteById("1");
    }
    
    @Test
    void shouldSearchProducts() {
        // Given
        List<Product> products = Arrays.asList(testProduct);
        when(productRepository.findByNameContainingIgnoreCase("Laptop")).thenReturn(products);
        
        // When
        List<Product> result = productService.searchProducts("Laptop");
        
        // Then
        assertNotNull(result);
        assertEquals(1, result.size());
        verify(productRepository, times(1)).findByNameContainingIgnoreCase("Laptop");
    }
    
    @Test
    void shouldUpdateStock() {
        // Given
        when(productRepository.findById("1")).thenReturn(Optional.of(testProduct));
        when(productRepository.save(any(Product.class))).thenReturn(testProduct);
        
        // When
        boolean result = productService.updateStock("1", -2);
        
        // Then
        assertTrue(result);
        verify(productRepository, times(1)).findById("1");
        verify(productRepository, times(1)).save(any(Product.class));
    }
    
    @Test
    void shouldThrowExceptionWhenInsufficientStock() {
        // Given
        when(productRepository.findById("1")).thenReturn(Optional.of(testProduct));
        
        // When & Then
        assertThrows(RuntimeException.class, () -> {
            productService.updateStock("1", -20);
        });
    }
}
