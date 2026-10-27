package com.clothingstore.product;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.util.List;

@RestController
@RequestMapping("/api/{category:sarees|suits|panties|bras|dupattas}/{parentId}/matching")
public class MatchingItemController {
    private final MatchingItemService service;
    public MatchingItemController(MatchingItemService service) { this.service = service; }

    @GetMapping
    public List<MatchingItemResponse> list(@PathVariable String category, @PathVariable Long parentId) {
        return service.list(ClothingCategory.fromPath(category), parentId);
    }

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @ResponseStatus(HttpStatus.CREATED)
    public MatchingItemResponse create(@PathVariable String category, @PathVariable Long parentId,
                                       @Valid @ModelAttribute MatchingItemRequest request, @RequestPart MultipartFile image) {
        return service.create(ClothingCategory.fromPath(category), parentId, request, image);
    }

    @PutMapping(value = "/{id}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public MatchingItemResponse update(@PathVariable String category, @PathVariable Long parentId, @PathVariable Long id,
                                       @Valid @ModelAttribute MatchingItemRequest request,
                                       @RequestPart(required = false) MultipartFile image) {
        return service.update(ClothingCategory.fromPath(category), parentId, id, request, image);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable String category, @PathVariable Long parentId, @PathVariable Long id) {
        service.delete(ClothingCategory.fromPath(category), parentId, id);
    }
}
