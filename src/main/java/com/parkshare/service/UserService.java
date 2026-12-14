
package com.parkshare.service;

import java.util.List;

import com.parkshare.dto.UserRequestDTO;
import com.parkshare.dto.UserResponseDTO;

public interface UserService {

    UserResponseDTO registerUser(UserRequestDTO request);

    List<UserResponseDTO> getAllUsers();
}
