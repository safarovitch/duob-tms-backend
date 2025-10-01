package tj.abad.duobtms.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tj.abad.duobtms.database.projection.ProductOptionProjection;
import tj.abad.duobtms.dto.ProductDto;
import tj.abad.duobtms.exception.ConflictToDeleteException;
import tj.abad.duobtms.request.GetAllRequestParams;
import tj.abad.duobtms.service.ProductService;

import javax.validation.Valid;
import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("products")
public class ProductController {
    private final ProductService service;

    @PostMapping("")
    public ResponseEntity<ProductDto> create(@Valid @RequestBody ProductDto productDto) {
        return ResponseEntity.ok(service.save(productDto));
    }

    @PutMapping("")
    public ResponseEntity<ProductDto> update(@Valid @RequestBody ProductDto productDto) {
        return ResponseEntity.accepted().body(service.update(productDto));
    }

    @PutMapping("/{productId}")
    public ResponseEntity setDefault(@PathVariable Long productId) {
        service.setDefault(productId);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("{productId}")
    public ResponseEntity delete(@PathVariable Long productId) throws ConflictToDeleteException {
        service.delete(productId);
        return ResponseEntity.ok().build();
    }

    @GetMapping("")
    public ResponseEntity<Page<ProductDto>> getAll(@Valid GetAllRequestParams requestParams) {
        return ResponseEntity.accepted().body(service.getAll(requestParams));
    }

    @GetMapping("all")
    public ResponseEntity<List<ProductDto>> getAll() {
        return ResponseEntity.accepted().body(service.getAll());
    }

    @GetMapping("/option")
    public ResponseEntity<List<ProductOptionProjection>> getAllForOption() {
        return ResponseEntity.ok(service.getAllForOption());
    }
}
