package Jwt_token.repository;

import Jwt_token.model.TestProducts;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TestProductsRepo extends JpaRepository<TestProducts,Long> {
}
