package com.clothingstore.product;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.NoRepositoryBean;
import java.util.List;

@NoRepositoryBean
public interface MatchingItemRepository<T extends MatchingClothingProduct> extends JpaRepository<T, Long> {
    List<T> findByProductNumber(int productNumber);
}
