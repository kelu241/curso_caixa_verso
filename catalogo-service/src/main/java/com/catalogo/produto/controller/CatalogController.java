package com.catalogo.produto.controller;

import com.catalogo.produto.domain.Product;

import com.catalogo.produto.usecases.GetProductUseCase;
import com.catalogo.produto.usecases.ListProductsUseCase;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
import java.util.UUID;

// @RestController
// public class ProdutoController {
//     private final SpringDataProductRepository repository;

//     public ProdutoController(SpringDataProductRepository repository) {
//         this.repository = repository;
//     }

//     @GetMapping("/products")
//     public List<JpaProductEntity> listProducts() {
//         return repository.findAll();
//     }
// }
@RestController
@RequestMapping("/catalog/products")
public class CatalogController {
  private final ListProductsUseCase listProducts;
  private final GetProductUseCase getProduct;

  public CatalogController(ListProductsUseCase listProducts, GetProductUseCase getProduct) {
    this.listProducts = listProducts;
    this.getProduct = getProduct;
  }

  @GetMapping
  public List<Product> list() {
    return listProducts.execute();
  }

  @GetMapping("/{id}")
  public Product get(@PathVariable UUID id) {
    return getProduct.execute(id);
  }
}
