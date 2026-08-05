package sn.codeur.springbootrestclient.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import sn.codeur.springbootrestclient.client.ProductClient;
import sn.codeur.springbootrestclient.dto.ProductDTO;

/**
 * Expose les produits du service distant, consommés via Feign.
 */
@RestController
@RequestMapping("/produits")
public class ProductController {

    private final ProductClient productClient;

    public ProductController(ProductClient productClient) {
        this.productClient = productClient;
    }

    @GetMapping
    public List<ProductDTO> getAll() {
        return productClient.getAll();
    }

    @GetMapping("/{id}")
    public ProductDTO getOne(@PathVariable Long id) {
        return productClient.getOne(id);
    }

    @PostMapping
    public ProductDTO create(@RequestBody ProductDTO product) {
        return productClient.create(product);
    }

    @PutMapping("/{id}")
    public ProductDTO update(@PathVariable Long id, @RequestBody ProductDTO product) {
        return productClient.update(id, product);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        productClient.delete(id);
        return ResponseEntity.noContent().build();
    }
}
