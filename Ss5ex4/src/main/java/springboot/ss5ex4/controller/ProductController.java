package springboot.ss5ex4.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import springboot.ss5ex4.entity.Product;
import springboot.ss5ex4.repository.ProductRepository;

import java.util.Map;

@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductRepository productRepository;

    @PostMapping
    public ResponseEntity<Product> create(
            @Valid @RequestBody Product product
    ) {

        Product saved = productRepository.save(product);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateFull(
            @PathVariable Long id,
            @Valid @RequestBody Product product
    ) {

        if (!productRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        product.setId(id);

        Product updated = productRepository.save(product);

        return ResponseEntity.ok(updated);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<?> updatePartial(
            @PathVariable Long id,
            @RequestBody Map<String, Object> updates
    ) {

        Product product = productRepository
                .findById(id)
                .orElse(null);

        if (product == null) {
            return ResponseEntity.notFound().build();
        }

        if (updates.containsKey("name")) {
            product.setName(
                    updates.get("name").toString()
            );
        }

        if (updates.containsKey("price")) {
            product.setPrice(
                    Double.parseDouble(
                            updates.get("price").toString()
                    )
            );
        }

        Product updated = productRepository.save(product);

        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @PathVariable Long id
    ) {

        if (!productRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        productRepository.deleteById(id);

        return ResponseEntity.noContent().build();
    }
}