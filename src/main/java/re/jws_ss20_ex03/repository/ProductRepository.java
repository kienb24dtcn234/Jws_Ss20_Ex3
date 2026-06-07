package re.jws_ss20_ex03.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import re.jws_ss20_ex03.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
