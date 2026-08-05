package sn.codeur.springbootrestclient.client;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import sn.codeur.springbootrestclient.dto.ProductDTO;

@FeignClient(name = "product-service", url = "${product.service.url}")
public interface ProductClient {

    @GetMapping(value = "/api/produits", produces = MediaType.APPLICATION_JSON_VALUE)
    List<ProductDTO> getAll();

    @GetMapping(value = "/api/produits/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    ProductDTO getOne(@PathVariable("id") Long id);

    @PostMapping(value = "/api/produits", consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE)
    ProductDTO create(@RequestBody ProductDTO product);

    @PutMapping(value = "/api/produits/{id}", consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE)
    ProductDTO update(@PathVariable("id") Long id, @RequestBody ProductDTO product);

    @DeleteMapping("/api/produits/{id}")
    void delete(@PathVariable("id") Long id);
}
