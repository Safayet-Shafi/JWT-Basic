package Jwt_token.service;



import Jwt_token.dto.ResponseDTO;
import Jwt_token.dto.UserInformationDTO;

import java.security.NoSuchAlgorithmException;
import java.util.List;

public interface UserInformationService {

    ResponseDTO postUser(UserInformationDTO userInformationDTO) throws NoSuchAlgorithmException;

    String getUserPasswordByusername(String username);

    List<UserInformationDTO> getAllUser();
}
