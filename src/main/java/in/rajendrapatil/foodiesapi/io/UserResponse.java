package in.rajendrapatil.foodiesapi.io;

import lombok.Builder;
import lombok.Data;
import  lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserResponse {
    private String id;
    private String name;
    private String email;
}
