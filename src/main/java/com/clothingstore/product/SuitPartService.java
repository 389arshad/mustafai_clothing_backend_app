package com.clothingstore.product;

import com.clothingstore.storage.R2StorageService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import java.util.List;

@Service
public class SuitPartService {
    private final SuitRepository suits;
    private final SuitPartRepository parts;
    private final R2StorageService storage;

    public SuitPartService(SuitRepository suits, SuitPartRepository parts, R2StorageService storage) {
        this.suits = suits; this.parts = parts; this.storage = storage;
    }

    public List<SuitPart> list(Long suitId) {
        requireSuit(suitId);
        return parts.findBySuitIdOrderByPartType(suitId);
    }

    @Transactional
    public SuitPart upsert(Long suitId, SuitPartType type, MultipartFile image) {
        Suit suit = requireSuit(suitId);
        SuitPart part = parts.findBySuitIdAndPartType(suitId, type).orElseGet(() -> {
            SuitPart created = new SuitPart();
            created.setSuit(suit);
            created.setPartType(type);
            return created;
        });
        if (image == null || image.isEmpty()) throw new IllegalArgumentException("A suit part image is required");
        String previous = part.getImageLink();
        String replacement = storage.upload("suit-parts/" + type.getPath(), image);
        part.setImageLink(replacement);
        SuitPart saved = parts.saveAndFlush(part);
        if (previous != null && !previous.isBlank()) storage.delete(previous);
        return saved;
    }

    @Transactional
    public void delete(Long suitId, Long partId) {
        SuitPart part = parts.findById(partId).orElseThrow(() -> new ProductNotFoundException("Suit part not found"));
        if (!part.getSuit().getId().equals(suitId)) throw new ProductNotFoundException("Suit part not found");
        parts.delete(part);
        parts.flush();
        storage.delete(part.getImageLink());
    }

    private Suit requireSuit(Long id) { return suits.findById(id).orElseThrow(() -> new ProductNotFoundException("Suit not found")); }
}
