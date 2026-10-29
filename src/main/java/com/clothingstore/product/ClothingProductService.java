package com.clothingstore.product;

import com.clothingstore.storage.R2StorageService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.List;

@Service
public class ClothingProductService {
    private final SareeRepository sarees;
    private final SuitRepository suits;
    private final SuitPieceRepository suitPieces;
    private final PantyRepository panties;
    private final BraRepository bras;
    private final DupattaRepository dupattas;
    private final R2StorageService storageService;

    public ClothingProductService(SareeRepository sarees, SuitRepository suits, SuitPieceRepository suitPieces, PantyRepository panties,
                                  BraRepository bras, DupattaRepository dupattas, R2StorageService storageService) {
        this.sarees = sarees; this.suits = suits; this.suitPieces = suitPieces; this.panties = panties; this.bras = bras; this.dupattas = dupattas;
        this.storageService = storageService;
    }

    @Transactional(readOnly = true)
    public Page<? extends ClothingProduct> list(ClothingCategory category, Pageable pageable) {
        Page<? extends ClothingProduct> products = switch (category) {
            case SAREES -> sarees.findAll(pageable); case SUITS -> suits.findAll(pageable); case SUIT_PIECES -> suitPieces.findAll(pageable);
            case PANTIES -> panties.findAll(pageable); case BRAS -> bras.findAll(pageable); case DUPATTAS -> dupattas.findAll(pageable);
        };
        initializeAvailableColors(products);
        return products;
    }
    @Transactional(readOnly = true)
    public Page<? extends ClothingProduct> findByCategoryAndColor(ClothingCategory category, String color, Pageable pageable) {
        Page<? extends ClothingProduct> products = switch (category) {
            case SAREES -> sarees.findByColorIgnoreCase(color, pageable); case SUITS -> suits.findByColorIgnoreCase(color, pageable); case SUIT_PIECES -> suitPieces.findByColorIgnoreCase(color, pageable);
            case PANTIES -> panties.findByColorIgnoreCase(color, pageable); case BRAS -> bras.findByColorIgnoreCase(color, pageable);
            case DUPATTAS -> dupattas.findByColorIgnoreCase(color, pageable);
        };
        initializeAvailableColors(products);
        return products;
    }
    @Transactional(readOnly = true)
    public ClothingProduct findByIdAndColor(ClothingCategory category, Long id, String color) {
        ClothingProduct product = switch (category) {
            case SAREES -> sarees.findByIdAndColorIgnoreCase(id, color).orElseThrow(this::notFound);
            case SUITS -> suits.findByIdAndColorIgnoreCase(id, color).orElseThrow(this::notFound);
            case SUIT_PIECES -> suitPieces.findByIdAndColorIgnoreCase(id, color).orElseThrow(this::notFound);
            case PANTIES -> panties.findByIdAndColorIgnoreCase(id, color).orElseThrow(this::notFound);
            case BRAS -> bras.findByIdAndColorIgnoreCase(id, color).orElseThrow(this::notFound);
            case DUPATTAS -> dupattas.findByIdAndColorIgnoreCase(id, color).orElseThrow(this::notFound);
        };
        initializeAvailableColor(product);
        return product;
    }
    @Transactional(readOnly = true)
    public List<? extends ClothingProduct> findFeatured(ClothingCategory category) {
        List<? extends ClothingProduct> products = switch (category) {
            case SAREES -> sarees.findByIsFeaturedTrueOrderByProductNumberAsc();
            case SUITS -> suits.findByIsFeaturedTrueOrderByProductNumberAsc();
            case SUIT_PIECES -> suitPieces.findByIsFeaturedTrueOrderByProductNumberAsc();
            case PANTIES -> panties.findByIsFeaturedTrueOrderByProductNumberAsc();
            case BRAS -> bras.findByIsFeaturedTrueOrderByProductNumberAsc();
            case DUPATTAS -> dupattas.findByIsFeaturedTrueOrderByProductNumberAsc();
        };
        initializeAvailableColors(products);
        return products;
    }
    @Transactional(readOnly = true)
    public ClothingProduct get(ClothingCategory category, Long id) {
        ClothingProduct product = find(category, id);
        initializeAvailableColor(product);
        return product;
    }

    @Transactional
    public ClothingProduct create(ClothingCategory category, ProductRequest request, MultipartFile image) {
        ClothingProduct product = newProduct(category);
        apply(product, request);
        product.setProductNumber(nextProductNumber(category));
        String uploadedImageLink = storageService.upload(category, image);
        product.setImageLink(uploadedImageLink);
        try {
            return save(category, product);
        } catch (RuntimeException saveFailure) {
            try {
                storageService.delete(uploadedImageLink);
            } catch (RuntimeException cleanupFailure) {
                saveFailure.addSuppressed(cleanupFailure);
            }
            throw saveFailure;
        }
    }

    @Transactional
    public ClothingProduct update(ClothingCategory category, Long id, ProductRequest request, MultipartFile image) {
        ClothingProduct product = find(category, id);
        apply(product, request);
        if (image == null || image.isEmpty()) return save(category, product);

        String previousImageLink = product.getImageLink();
        String replacementImageLink = storageService.upload(category, image);
        product.setImageLink(replacementImageLink);
        ClothingProduct savedProduct = saveAndFlush(category, product);

        try {
            if (previousImageLink != null && !previousImageLink.isBlank()) {
                storageService.delete(previousImageLink);
            }
            return savedProduct;
        } catch (RuntimeException cleanupFailure) {
            try {
                storageService.delete(replacementImageLink);
            } catch (RuntimeException ignored) {
                cleanupFailure.addSuppressed(ignored);
            }
            throw cleanupFailure;
        }
    }

    @Transactional
    public void delete(ClothingCategory category, Long id) {
        ClothingProduct product = find(category, id);
        deleteAndFlush(category, product);
        storageService.delete(product.getImageLink());
    }

    private ClothingProduct find(ClothingCategory category, Long id) {
        return switch (category) {
            case SAREES -> sarees.findById(id).orElseThrow(this::notFound);
            case SUITS -> suits.findById(id).orElseThrow(this::notFound);
            case SUIT_PIECES -> suitPieces.findById(id).orElseThrow(this::notFound);
            case PANTIES -> panties.findById(id).orElseThrow(this::notFound);
            case BRAS -> bras.findById(id).orElseThrow(this::notFound);
            case DUPATTAS -> dupattas.findById(id).orElseThrow(this::notFound);
        };
    }

    private ProductNotFoundException notFound() { return new ProductNotFoundException("Product not found"); }

    private int nextProductNumber(ClothingCategory category) {
        int current = switch (category) {
            case SAREES -> sarees.findTopByOrderByProductNumberDesc().map(ClothingProduct::getProductNumber).orElse(0);
            case SUITS -> suits.findTopByOrderByProductNumberDesc().map(ClothingProduct::getProductNumber).orElse(0);
            case SUIT_PIECES -> suitPieces.findTopByOrderByProductNumberDesc().map(ClothingProduct::getProductNumber).orElse(0);
            case PANTIES -> panties.findTopByOrderByProductNumberDesc().map(ClothingProduct::getProductNumber).orElse(0);
            case BRAS -> bras.findTopByOrderByProductNumberDesc().map(ClothingProduct::getProductNumber).orElse(0);
            case DUPATTAS -> dupattas.findTopByOrderByProductNumberDesc().map(ClothingProduct::getProductNumber).orElse(0);
        };
        if (current == Integer.MAX_VALUE) throw new IllegalStateException("No product numbers available");
        return current + 1;
    }


    private void initializeAvailableColors(Iterable<? extends ClothingProduct> products) {
        for (ClothingProduct product : products) {
            initializeAvailableColor(product);
        }
    }

    private void initializeAvailableColor(ClothingProduct product) {
        if (product instanceof Saree saree) {
            saree.getAvailableColor();
        } else if (product instanceof Suit suit) {
            suit.getAvailableColor();
        }
    }

    private ClothingProduct newProduct(ClothingCategory category) {
        return switch (category) {
            case SAREES -> new Saree(); case SUITS -> new Suit(); case SUIT_PIECES -> new SuitPiece(); case PANTIES -> new Panty();
            case BRAS -> new Bra(); case DUPATTAS -> new Dupatta();
        };
    }
    private ClothingProduct save(ClothingCategory category, ClothingProduct product) {
        return switch (category) {
            case SAREES -> sarees.save((Saree) product); case SUITS -> suits.save((Suit) product); case SUIT_PIECES -> suitPieces.save((SuitPiece) product);
            case PANTIES -> panties.save((Panty) product); case BRAS -> bras.save((Bra) product);
            case DUPATTAS -> dupattas.save((Dupatta) product);
        };
    }
    private ClothingProduct saveAndFlush(ClothingCategory category, ClothingProduct product) {
        return switch (category) {
            case SAREES -> sarees.saveAndFlush((Saree) product); case SUITS -> suits.saveAndFlush((Suit) product); case SUIT_PIECES -> suitPieces.saveAndFlush((SuitPiece) product);
            case PANTIES -> panties.saveAndFlush((Panty) product); case BRAS -> bras.saveAndFlush((Bra) product);
            case DUPATTAS -> dupattas.saveAndFlush((Dupatta) product);
        };
    }
    private void deleteAndFlush(ClothingCategory category, ClothingProduct product) {
        switch (category) {
            case SAREES -> { sarees.delete((Saree) product); sarees.flush(); }
            case SUITS -> { suits.delete((Suit) product); suits.flush(); }
            case SUIT_PIECES -> { suitPieces.delete((SuitPiece) product); suitPieces.flush(); }
            case PANTIES -> { panties.delete((Panty) product); panties.flush(); }
            case BRAS -> { bras.delete((Bra) product); bras.flush(); }
            case DUPATTAS -> { dupattas.delete((Dupatta) product); dupattas.flush(); }
        }
    }

    private void apply(ClothingProduct product, ProductRequest request) {
        product.setSmallOverlayText(request.smallOverlayText()); product.setTitle(request.title());
        product.setDescription(request.description()); product.setSmallDescription(request.smallDescription());
        product.setColor(request.color()); product.setColorHexacode(request.colorHexacode());
        product.setFabricType(request.fabricType()); product.setSize(request.size());
        product.setPrice(request.price()); product.setDiscount(request.discount());
        product.setPurpose(request.purpose());
        if (request.isFeatured() != null && !request.isFeatured().isBlank()) {
            product.setFeatured(Boolean.parseBoolean(request.isFeatured()));
        }
    }
}
