package Jwt_token.service;

import Jwt_token.dto.TestProductsDTO;
import Jwt_token.model.TestProducts;

import java.util.List;

public interface TestProductsService {

    List<TestProductsDTO> getAllProducts ();

//    List<TestProducts> getAllProducts ();
}
