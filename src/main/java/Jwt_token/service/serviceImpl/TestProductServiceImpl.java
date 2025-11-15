package Jwt_token.service.serviceImpl;

import Jwt_token.dto.TestProductsDTO;
import Jwt_token.model.TestProducts;
import Jwt_token.repository.TestProductsRepo;
import Jwt_token.service.TestProductsService;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
@Service

public class TestProductServiceImpl implements TestProductsService {

    private final TestProductsRepo testProductsRepo;

    private final ModelMapper mapper;

    public TestProductServiceImpl(TestProductsRepo testProductsRepo, ModelMapper mapper) {
        this.testProductsRepo = testProductsRepo;
        this.mapper = mapper;
    }


    @Override
    public List<TestProductsDTO> getAllProducts() {
        List<TestProducts> products=testProductsRepo.findAll();
        return products.stream()  // Convert the collection 'employees' into a Stream
                .map(product -> maptoDTO(product))  // Map each 'employee' object to its corresponding DTO using the 'mapToDTO' function
                .toList();  // Convert the resulting Stream into a List
    }

//    @Override
//    public List<TestProducts> getAllProducts() {
//        List<TestProducts> products=testProductsRepo.findAll();
//        System.out.println("products = " + products);
//        return products;
//    }

    private TestProductsDTO maptoDTO(TestProducts testProducts) {
        TestProductsDTO testProductsDTO = mapper.map(testProducts, TestProductsDTO.class);
        return testProductsDTO;
    }

//    private TestProductsDTO mapToDTO(TestProducts product) {
//        TestProductsDTO dto = new TestProductsDTO();
//        dto.setId(product.getId());
//        dto.setProductId(product.getProductId());
//        dto.setProductName(product.getProductName());
//        dto.setProductPrise(product.getProductPrise());
//        return dto;
//    }

}
