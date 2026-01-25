package in.rajendrapatil.foodiesapi.service;

import in.rajendrapatil.foodiesapi.io.CartRequest;
import in.rajendrapatil.foodiesapi.io.CartResponse;

public interface CartService {

    public CartResponse addToCart(CartRequest request);

    CartResponse getCart();

    void clearCart();

    CartResponse removeFromCart(CartRequest cartRequest);
}
