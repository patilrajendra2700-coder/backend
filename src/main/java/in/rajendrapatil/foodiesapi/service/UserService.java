package in.rajendrapatil.foodiesapi.service;


import in.rajendrapatil.foodiesapi.io.UserRequest;
import in.rajendrapatil.foodiesapi.io.UserResponse;

public interface UserService {

    UserResponse registerUser(UserRequest userRequest);

   String findByuserId();
}
