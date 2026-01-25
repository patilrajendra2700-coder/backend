package in.rajendrapatil.foodiesapi.service;


import in.rajendrapatil.foodiesapi.entity.UserEntity;
import in.rajendrapatil.foodiesapi.io.UserRequest;
import in.rajendrapatil.foodiesapi.io.UserResponse;
import in.rajendrapatil.foodiesapi.repository.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class UserServiceImpl implements UserService{

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationFacade authenticationFacade;


    @Override
    public UserResponse registerUser(UserRequest userRequest) {
        UserEntity newUser = covertToEntity(userRequest);
        UserEntity registeredUser = userRepository.save(newUser);
        return covertToResponse(registeredUser);
    }

    @Override
    public String findByuserId() {
        String loggedInUserEmail=authenticationFacade.getAuthentication().getName();
        UserEntity loggedInUser=userRepository.findByEmail(loggedInUserEmail).orElseThrow(()->new UsernameNotFoundException("User not found"));
        return loggedInUser.getId();
    }

    private UserEntity covertToEntity(UserRequest request){
        return UserEntity.builder()
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .name(request.getName())
                .build();
    }

    private UserResponse covertToResponse(UserEntity registeredUser) {
        return UserResponse.builder()
                .id(registeredUser.getId())
                .name(registeredUser.getName())
                .email(registeredUser.getEmail())
                .build();

    }
}
