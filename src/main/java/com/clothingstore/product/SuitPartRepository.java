package com.clothingstore.product;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface SuitPartRepository extends JpaRepository<SuitPart, Long> {
    List<SuitPart> findBySuitIdOrderByPartType(Long suitId);
    Optional<SuitPart> findBySuitIdAndPartType(Long suitId, SuitPartType partType);
}
