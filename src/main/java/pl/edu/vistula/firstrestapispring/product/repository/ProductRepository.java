package pl.edu.vistula.firstrestapispring.product.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pl.edu.vistula.firstrestapispring.product.domain.Product;
import java.util.List;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Repository

public interface ProductRepository extends JpaRepository <Product, Long>{

}