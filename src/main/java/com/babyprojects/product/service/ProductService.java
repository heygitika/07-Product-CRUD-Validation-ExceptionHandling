package com.babyprojects.product.service;

import com.babyprojects.product.dto.ProductRequest;
import com.babyprojects.product.dto.ProductResponse;
import com.babyprojects.product.entity.ProductEntity;
import com.babyprojects.product.exception.ResourceNotFoundException;
import com.babyprojects.product.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<ProductResponse> findAll() {
        return productRepository.findAll().stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public ProductResponse findById(String id) {
        ProductEntity entity = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + id));
        return toResponse(entity);
    }

    public ProductResponse create(ProductRequest request) {
        ProductEntity entity = new ProductEntity(
                request.getName(),
                request.getDescription(),
                request.getPrice()
        );
        entity = productRepository.save(entity);
        return toResponse(entity);
    }

    public ProductResponse update(String id, ProductRequest request) {
        ProductEntity entity = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + id));
        entity.setName(request.getName());
        entity.setDescription(request.getDescription());
        entity.setPrice(request.getPrice());
        entity = productRepository.save(entity);
        return toResponse(entity);
    }

    public void delete(String id) {
        if (!productRepository.existsById(id)) {
            throw new ResourceNotFoundException("Product not found with id: " + id);
        }
        productRepository.deleteById(id);
    }

    private ProductResponse toResponse(ProductEntity e) {
        return new ProductResponse(e.getId(), e.getName(), e.getDescription(), e.getPrice());
    }
}
