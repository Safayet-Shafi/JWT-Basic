package Jwt_token.controller;

import Jwt_token.dto.TestProductsDTO;
import Jwt_token.model.TestProducts;
import Jwt_token.service.TestProductsService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class TestProductsController {

    private final TestProductsService testProductsService;

    public TestProductsController(TestProductsService testProductsService) {
        this.testProductsService = testProductsService;
    }
    @GetMapping()
    public List<TestProductsDTO> getAllProducts() {
        return testProductsService.getAllProducts();
    }

//    @GetMapping()
//    public List<TestProducts> getAllProducts() {
//        return testProductsService.getAllProducts();
//    }

}
