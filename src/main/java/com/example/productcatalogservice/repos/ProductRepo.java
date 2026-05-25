package com.example.productcatalogservice.repos;

import com.example.productcatalogservice.models.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepo extends JpaRepository<Product, Long> {
    Optional<Product> findById(Long id);

    List<Product> findAll();

    Product save(Product entity);

    void deleteById(Long id);

    List<Product> findProductsByPriceBetween(Double minPrice, Double maxPrice);
    List<Product> findAllByOrderByPrice();

    // Run custom queries via JPA

    //"SELECT c.name from product p join Category c on p.category_id=c.id where p.id=1"

    @Query("select c.name from Product p join Category c on p.category.id=c.id where p.id=?1")
    List<Product> getCategoryNameCorrespondingToProductId( Long id );

    // Will error out
//    @Query("SELECT c.name from Product p join Category c on p.category.id=c.id where p.id=:product")
//    String getCategoryNameCorrespondingToProduct(Product product);


}
