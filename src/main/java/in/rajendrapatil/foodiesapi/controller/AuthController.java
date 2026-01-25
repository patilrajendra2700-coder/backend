package in.rajendrapatil.foodiesapi.controller;


import in.rajendrapatil.foodiesapi.io.AuthenticationRequest;
import in.rajendrapatil.foodiesapi.io.AuthenticationResponse;
import in.rajendrapatil.foodiesapi.service.AppUserDetailsService;
import in.rajendrapatil.foodiesapi.util.JwtUtil;
import lombok.AllArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
@AllArgsConstructor
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final AppUserDetailsService userDetailsService;

    private final JwtUtil jwtUtil;

    @PostMapping("/login")
    public AuthenticationResponse login(@RequestBody AuthenticationRequest request){
            authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(request.getEmail(),request.getPassword()));
            final UserDetails user=userDetailsService.loadUserByUsername(request.getEmail());
            final String jwtToken=jwtUtil.generateToken(user);
            return new AuthenticationResponse(request.getEmail(),jwtToken);
    }
}
