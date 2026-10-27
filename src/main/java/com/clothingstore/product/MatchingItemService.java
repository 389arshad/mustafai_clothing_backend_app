package com.clothingstore.product;

import com.clothingstore.storage.R2StorageService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import java.util.List;

@Service
public class MatchingItemService {
    private final SareeRepository sarees;
    private final SuitRepository suits;
    private final PantyRepository panties;
    private final BraRepository bras;
    private final DupattaRepository dupattas;
    private final MatchingSareeRepository matchingSarees;
    private final MatchingSuitRepository matchingSuits;
    private final MatchingPantyRepository matchingPanties;
    private final MatchingBraRepository matchingBras;
    private final MatchingDupattaRepository matchingDupattas;
    private final R2StorageService storage;

    public MatchingItemService(SareeRepository sarees, SuitRepository suits, PantyRepository panties, BraRepository bras,
                               DupattaRepository dupattas, MatchingSareeRepository matchingSarees, MatchingSuitRepository matchingSuits,
                               MatchingPantyRepository matchingPanties, MatchingBraRepository matchingBras,
                               MatchingDupattaRepository matchingDupattas, R2StorageService storage) {
        this.sarees = sarees; this.suits = suits; this.panties = panties; this.bras = bras; this.dupattas = dupattas;
        this.matchingSarees = matchingSarees; this.matchingSuits = matchingSuits; this.matchingPanties = matchingPanties;
        this.matchingBras = matchingBras; this.matchingDupattas = matchingDupattas; this.storage = storage;
    }

    public List<MatchingItemResponse> list(ClothingCategory category, Long parentId) {
        int productNumber = parentProductNumber(category, parentId);
        return switch (category) {
            case SAREES -> matchingSarees.findByProductNumber(productNumber).stream().map(MatchingItemResponse::from).toList();
            case SUITS -> matchingSuits.findByProductNumber(productNumber).stream().map(MatchingItemResponse::from).toList();
            case PANTIES -> matchingPanties.findByProductNumber(productNumber).stream().map(MatchingItemResponse::from).toList();
            case BRAS -> matchingBras.findByProductNumber(productNumber).stream().map(MatchingItemResponse::from).toList();
            case DUPATTAS -> matchingDupattas.findByProductNumber(productNumber).stream().map(MatchingItemResponse::from).toList();
            case SUIT_PIECES -> throw unsupported(category);
        };
    }

    @Transactional
    public MatchingItemResponse create(ClothingCategory category, Long parentId, MatchingItemRequest request, MultipartFile image) {
        int productNumber = parentProductNumber(category, parentId);
        if (image == null || image.isEmpty()) throw new IllegalArgumentException("A matching item image is required");
        MatchingClothingProduct item = newItem(category);
        item.setProductNumber(productNumber); item.setSize(request.size()); item.setColor(request.color()); item.setColorHexaCode(request.colorHexaCode());
        item.setImageLink(storage.upload("matching/" + category.getPath(), image));
        return MatchingItemResponse.from(save(category, item));
    }

    @Transactional
    public MatchingItemResponse update(ClothingCategory category, Long parentId, Long id, MatchingItemRequest request, MultipartFile image) {
        int productNumber = parentProductNumber(category, parentId);
        MatchingClothingProduct item = find(category, id);
        if (item.getProductNumber() != productNumber) throw notFound();
        item.setSize(request.size()); item.setColor(request.color()); item.setColorHexaCode(request.colorHexaCode());
        if (image != null && !image.isEmpty()) {
            String previous = item.getImageLink();
            String replacement = storage.upload("matching/" + category.getPath(), image);
            item.setImageLink(replacement);
            item = saveAndFlush(category, item);
            if (previous != null && !previous.isBlank()) storage.delete(previous);
        } else item = save(category, item);
        return MatchingItemResponse.from(item);
    }

    @Transactional
    public void delete(ClothingCategory category, Long parentId, Long id) {
        int productNumber = parentProductNumber(category, parentId);
        MatchingClothingProduct item = find(category, id);
        if (item.getProductNumber() != productNumber) throw notFound();
        deleteAndFlush(category, item);
        storage.delete(item.getImageLink());
    }

    private int parentProductNumber(ClothingCategory category, Long id) {
        return switch (category) {
            case SAREES -> sarees.findById(id).orElseThrow(this::notFound).getProductNumber();
            case SUITS -> suits.findById(id).orElseThrow(this::notFound).getProductNumber();
            case PANTIES -> panties.findById(id).orElseThrow(this::notFound).getProductNumber();
            case BRAS -> bras.findById(id).orElseThrow(this::notFound).getProductNumber();
            case DUPATTAS -> dupattas.findById(id).orElseThrow(this::notFound).getProductNumber();
            case SUIT_PIECES -> throw unsupported(category);
        };
    }

    private MatchingClothingProduct newItem(ClothingCategory category) {
        return switch (category) {
            case SAREES -> new MatchingSaree(); case SUITS -> new MatchingSuit(); case PANTIES -> new MatchingPanty();
            case BRAS -> new MatchingBra(); case DUPATTAS -> new MatchingDupatta(); case SUIT_PIECES -> throw unsupported(category);
        };
    }

    private MatchingClothingProduct find(ClothingCategory category, Long id) {
        return switch (category) {
            case SAREES -> matchingSarees.findById(id).orElseThrow(this::notFound);
            case SUITS -> matchingSuits.findById(id).orElseThrow(this::notFound);
            case PANTIES -> matchingPanties.findById(id).orElseThrow(this::notFound);
            case BRAS -> matchingBras.findById(id).orElseThrow(this::notFound);
            case DUPATTAS -> matchingDupattas.findById(id).orElseThrow(this::notFound);
            case SUIT_PIECES -> throw unsupported(category);
        };
    }

    private MatchingClothingProduct save(ClothingCategory category, MatchingClothingProduct item) {
        return switch (category) {
            case SAREES -> matchingSarees.save((MatchingSaree) item); case SUITS -> matchingSuits.save((MatchingSuit) item);
            case PANTIES -> matchingPanties.save((MatchingPanty) item); case BRAS -> matchingBras.save((MatchingBra) item);
            case DUPATTAS -> matchingDupattas.save((MatchingDupatta) item); case SUIT_PIECES -> throw unsupported(category);
        };
    }

    private MatchingClothingProduct saveAndFlush(ClothingCategory category, MatchingClothingProduct item) {
        return switch (category) {
            case SAREES -> matchingSarees.saveAndFlush((MatchingSaree) item); case SUITS -> matchingSuits.saveAndFlush((MatchingSuit) item);
            case PANTIES -> matchingPanties.saveAndFlush((MatchingPanty) item); case BRAS -> matchingBras.saveAndFlush((MatchingBra) item);
            case DUPATTAS -> matchingDupattas.saveAndFlush((MatchingDupatta) item); case SUIT_PIECES -> throw unsupported(category);
        };
    }

    private void deleteAndFlush(ClothingCategory category, MatchingClothingProduct item) {
        switch (category) {
            case SAREES -> { matchingSarees.delete((MatchingSaree) item); matchingSarees.flush(); }
            case SUITS -> { matchingSuits.delete((MatchingSuit) item); matchingSuits.flush(); }
            case PANTIES -> { matchingPanties.delete((MatchingPanty) item); matchingPanties.flush(); }
            case BRAS -> { matchingBras.delete((MatchingBra) item); matchingBras.flush(); }
            case DUPATTAS -> { matchingDupattas.delete((MatchingDupatta) item); matchingDupattas.flush(); }
            case SUIT_PIECES -> throw unsupported(category);
        }
    }

    private ProductNotFoundException notFound() { return new ProductNotFoundException("Matching item not found"); }
    private IllegalArgumentException unsupported(ClothingCategory category) { return new IllegalArgumentException("Matching items are not supported for " + category.getPath()); }
}
