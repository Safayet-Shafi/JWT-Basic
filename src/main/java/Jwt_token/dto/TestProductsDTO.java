package Jwt_token.dto;

import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class TestProductsDTO {
    private Long id;


    private String productId;


    private String productName;


    private String productPrise;
}
