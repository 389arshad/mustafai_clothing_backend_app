package com.clothingstore.product;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.Optional;
import java.util.List;
import org.springframework.data.repository.NoRepositoryBean;

@NoRepositoryBean
public interface ProductRepository<T extends ClothingProduct> extends JpaRepository<T, Long> {
    java.util.Optional<T> findTopByOrderByProductNumberDesc();
    Page<T> findByColorIgnoreCase(String color, Pageable pageable);
    Optional<T> findByIdAndColorIgnoreCase(Long id, String color);
    List<T> findByIsFeaturedTrueOrderByProductNumberAsc();
}
