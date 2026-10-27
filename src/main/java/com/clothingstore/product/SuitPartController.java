package com.clothingstore.product;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.util.List;

@RestController
@RequestMapping("/api/suits/{suitId}/parts")
public class SuitPartController {
    private final SuitPartService service;
    public SuitPartController(SuitPartService service) { this.service = service; }

    @GetMapping
    public List<SuitPart> list(@PathVariable Long suitId) { return service.list(suitId); }

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @ResponseStatus(HttpStatus.CREATED)
    public SuitPart upload(@PathVariable Long suitId, @RequestParam String partType, @RequestPart MultipartFile image) {
        return service.upsert(suitId, SuitPartType.fromPath(partType), image);
    }

    @PutMapping(value = "/{partId}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public SuitPart replace(@PathVariable Long suitId, @PathVariable Long partId, @RequestPart MultipartFile image) {
        SuitPart existing = service.list(suitId).stream().filter(part -> part.getId().equals(partId)).findFirst()
                .orElseThrow(() -> new ProductNotFoundException("Suit part not found"));
        return service.upsert(suitId, existing.getPartType(), image);
    }

    @DeleteMapping("/{partId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long suitId, @PathVariable Long partId) { service.delete(suitId, partId); }
}
