
package com.example.skill8.controller;

import com.example.skill8.entity.Product;
import com.example.skill8.repository.ProductRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

 private final ProductRepository repo;

 public ProductController(ProductRepository repo){
  this.repo=repo;
 }

 @GetMapping
 public List<Product> all(){
  return repo.findAll();
 }

 @GetMapping("/category/{category}")
 public List<Product> byCategory(@PathVariable String category){
  return repo.findByCategory(category);
 }

 @GetMapping("/filter")
 public List<Product> filter(@RequestParam double min,@RequestParam double max){
  return repo.findByPriceBetween(min,max);
 }

 @GetMapping("/sorted")
 public List<Product> sorted(){
  return repo.getSortedProducts();
 }

 @GetMapping("/expensive/{price}")
 public List<Product> expensive(@PathVariable double price){
  return repo.getExpensiveProducts(price);
 }
}
