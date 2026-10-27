package com.clothingstore.product;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductSearchController {
    private final ClothingProductService service;

    public ProductSearchController(ClothingProductService service) { this.service = service; }

    @GetMapping("/suits")
    public Page<Suit> suits(@PageableDefault(size = 12, sort = "id", direction = Sort.Direction.DESC) Pageable pageable) {
        return service.list(ClothingCategory.SUITS, pageable).map(product -> (Suit) product);
    }

    @GetMapping("/sarees")
    public Page<Saree> sarees(@PageableDefault(size = 12, sort = "id", direction = Sort.Direction.DESC) Pageable pageable) {
        return service.list(ClothingCategory.SAREES, pageable).map(product -> (Saree) product);
    }

    @GetMapping("/dupattas")
    public Page<Dupatta> dupattas(@PageableDefault(size = 12, sort = "id", direction = Sort.Direction.DESC) Pageable pageable) {
        return service.list(ClothingCategory.DUPATTAS, pageable).map(product -> (Dupatta) product);
    }

    @GetMapping("/bras")
    public Page<Bra> bras(@PageableDefault(size = 12, sort = "id", direction = Sort.Direction.DESC) Pageable pageable) {
        return service.list(ClothingCategory.BRAS, pageable).map(product -> (Bra) product);
    }

    @GetMapping("/panties")
    public Page<Panty> panties(@PageableDefault(size = 12, sort = "id", direction = Sort.Direction.DESC) Pageable pageable) {
        return service.list(ClothingCategory.PANTIES, pageable).map(product -> (Panty) product);
    }

    @GetMapping("/search")
    public Page<? extends ClothingProduct> search(@RequestParam String category, @RequestParam String color,
                                        @PageableDefault(size = 12, sort = "id", direction = Sort.Direction.DESC) Pageable pageable) {
        return service.findByCategoryAndColor(ClothingCategory.fromPath(category), color, pageable);
    }

    @GetMapping("/search-by-id-and-color")
    public ClothingProduct searchByIdAndColor(@RequestParam String category, @RequestParam Long id,
                                              @RequestParam String color) {
        return service.findByIdAndColor(ClothingCategory.fromPath(category), id, color);
    }

    @GetMapping("/featured")
    public List<? extends ClothingProduct> featured(@RequestParam String category) {
        return service.findFeatured(ClothingCategory.fromPath(category));
    }
}
