
package com.example.skill8.repository;

import com.example.skill8.entity.Product;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface ProductRepository extends JpaRepository<Product,Long>{

 List<Product> findByCategory(String category);

 List<Product> findByPriceBetween(double min,double max);

 @Query("SELECT p FROM Product p ORDER BY p.price ASC")
 List<Product> getSortedProducts();

 @Query("SELECT p FROM Product p WHERE p.price > :price")
 List<Product> getExpensiveProducts(@Param("price") double price);

 @Query("SELECT p FROM Product p WHERE p.category = :category")
 List<Product> getProductsByCategoryJPQL(@Param("category") String category);
}
