package in.rajendrapatil.foodiesapi.service;

import in.rajendrapatil.foodiesapi.entity.CartEntity;
import in.rajendrapatil.foodiesapi.io.CartRequest;
import in.rajendrapatil.foodiesapi.io.CartResponse;
import in.rajendrapatil.foodiesapi.repository.CartRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Service
@AllArgsConstructor
public class CartServiceImpl implements CartService {

    private final CartRepository cartRepository;
    private final UserService userService;

    @Override
    public CartResponse addToCart(CartRequest request) {
        String loggedInuserId = userService.findByuserId();
        Optional<CartEntity> cartOptional=cartRepository.findByUserId(loggedInuserId);
        CartEntity cart=cartOptional.orElseGet(()->new CartEntity(loggedInuserId,new HashMap<>()));
        Map<String, Integer> cartItems=cart.getItems();
        cartItems.put(request.getFoodId(), cartItems.getOrDefault(request.getFoodId(), 0) + 1);
        cart.setItems(cartItems);
        cart=cartRepository.save(cart);
        return convertToResponse(cart);

    }

    @Override
    public CartResponse getCart() {
        String loggedInuserId = userService.findByuserId();
        CartEntity entity=cartRepository.findByUserId(loggedInuserId).orElse(new CartEntity(null,loggedInuserId,new HashMap<>()));
        return convertToResponse(entity);
    }

    @Override
    public void clearCart() {
        String loggedInuserId = userService.findByuserId();
        cartRepository.deleteByUserId(loggedInuserId);
    }

    @Override
    public CartResponse removeFromCart(CartRequest cartRequest) {
        String loggedInuserId = userService.findByuserId();
        CartEntity entity=cartRepository.findByUserId(loggedInuserId).orElseThrow(()->new RuntimeException("Cart not found"));
        Map<String, Integer> cartItems=entity.getItems();
        if(cartItems.containsKey(cartRequest.getFoodId())){
            int currentQuantity=cartItems.get(cartRequest.getFoodId());
            if(currentQuantity>0){
                cartItems.put(cartRequest.getFoodId(),currentQuantity-1);
            }else{
                cartItems.remove(cartRequest.getFoodId());
            }
            entity=cartRepository.save(entity);

        }
        return convertToResponse(entity);
    }

    private CartResponse convertToResponse(CartEntity cartEntity){
        return CartResponse.builder()
                .id(cartEntity.getId())
                .userId(cartEntity.getUserId())
                .items(cartEntity.getItems())
                .build();
    }
}
