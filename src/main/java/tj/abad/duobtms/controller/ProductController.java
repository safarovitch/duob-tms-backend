package tj.abad.duobtms.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tj.abad.duobtms.dto.ProductDto;
import tj.abad.duobtms.exception.ConflictToDeleteException;
import tj.abad.duobtms.exception.DuplicateException;
import tj.abad.duobtms.request.GetAllRequestParams;
import tj.abad.duobtms.service.ProductService;

import javax.validation.Valid;
import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("products")
public class ProductController {
    private final ProductService productService;

    @PostMapping("")
    public ResponseEntity<ProductDto> create(@Valid @RequestBody ProductDto productDto) throws DuplicateException {
        return ResponseEntity.accepted().body(productService.save(productDto));
    }

    @PutMapping("")
    public ResponseEntity<ProductDto> update(@Valid @RequestBody ProductDto productDto) throws DuplicateException {
        return ResponseEntity.accepted().body(productService.update(productDto));
    }

    @DeleteMapping("{productId}")
    public ResponseEntity delete(@PathVariable Long productId) throws ConflictToDeleteException {
        productService.delete(productId);
        return ResponseEntity.ok().build();
    }

    @GetMapping("")
    public ResponseEntity<Page<ProductDto>> getAll(@Valid GetAllRequestParams requestParams) {
        return ResponseEntity.accepted().body(productService.getAll(requestParams));
    }

    @GetMapping("all")
    public ResponseEntity<List<ProductDto>> getAll() {
        return ResponseEntity.accepted().body(productService.getAll());
    }
}
