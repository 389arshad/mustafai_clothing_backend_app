package com.clothingstore.product;

import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/{category:sarees|suits|suit-pieces|panties|bras|dupattas}")
public class ClothingProductController {
    private final ClothingProductService service;
    public ClothingProductController(ClothingProductService service) { this.service = service; }

    @GetMapping
    public Page<? extends ClothingProduct> list(@PathVariable String category,
                                      @PageableDefault(size = 12, sort = "id", direction = Sort.Direction.DESC) Pageable pageable) {
        return service.list(category(category), pageable);
    }
    @GetMapping("/{id}") public ClothingProduct get(@PathVariable String category, @PathVariable Long id) { return service.get(category(category), id); }

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @ResponseStatus(HttpStatus.CREATED)
    public ClothingProduct create(@PathVariable String category, @Valid @ModelAttribute ProductRequest request,
                                  @RequestPart MultipartFile image) {
        return service.create(category(category), request, image);
    }

    @PutMapping(value = "/{id}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ClothingProduct update(@PathVariable String category, @PathVariable Long id, @Valid @ModelAttribute ProductRequest request,
                                  @RequestPart(required = false) MultipartFile image) {
        return service.update(category(category), id, request, image);
    }

    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable String category, @PathVariable Long id) { service.delete(category(category), id); }
    private ClothingCategory category(String value) { return ClothingCategory.fromPath(value); }
}
