package in.rajendrapatil.foodiesapi.io;

import lombok.Data;
import  lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AuthenticationRequest {

     private String email;
    private String password;
}
