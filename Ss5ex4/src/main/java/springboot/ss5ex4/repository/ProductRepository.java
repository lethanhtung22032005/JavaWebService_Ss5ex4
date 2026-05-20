package springboot.ss5ex4.repository;

import springboot.ss5ex4.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}