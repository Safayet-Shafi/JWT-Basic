package Jwt_token.controller;

import Jwt_token.dto.ResponseDTO;
import Jwt_token.dto.TestProductsDTO;
import Jwt_token.dto.UserInformationDTO;
import Jwt_token.service.UserInformationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.security.NoSuchAlgorithmException;
import java.util.List;

@RestController
@RequestMapping("/userinformation")
public class UserInformationController {

    @Autowired
    private UserInformationService userInformationService;

    @PostMapping("/userReg")
    ResponseDTO postUser(@RequestBody UserInformationDTO userInformationDTO) throws NoSuchAlgorithmException {
        System.out.println("userInformationDTO = " + userInformationDTO);
        return userInformationService.postUser(userInformationDTO);
    }

    @GetMapping("/user-check/{username}")
    public String getUserPasswordByusername(@PathVariable String username) {
        return userInformationService.getUserPasswordByusername(username);
    }

    @GetMapping("/allUser")
    public List<UserInformationDTO> getAllProducts() {
        return userInformationService.getAllUser();
    }
}