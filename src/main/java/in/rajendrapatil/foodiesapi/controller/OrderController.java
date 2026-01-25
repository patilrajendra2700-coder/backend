package in.rajendrapatil.foodiesapi.controller;


import com.razorpay.RazorpayException;
import in.rajendrapatil.foodiesapi.io.OrderRequest;
import in.rajendrapatil.foodiesapi.io.OrderResponse;
import in.rajendrapatil.foodiesapi.service.OrderService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/orders")
@AllArgsConstructor
public class OrderController {

      private final OrderService orderService;


      @PostMapping("/create")
      @ResponseStatus(HttpStatus.CREATED)
      public OrderResponse createOrderWithPayment(@RequestBody OrderRequest request) throws RazorpayException {
            OrderResponse response= orderService.createOrderWithPayment(request);
            return response;
      }

      @PostMapping("/verify")
      public void verifyPayment(@RequestBody Map<String,String> paymentData) throws RazorpayException{
            orderService.verifyPayment(paymentData,"paid");

      }

      @GetMapping
      public List<OrderResponse> getOrders(){
            return orderService.getUserOrders();
      }

      @DeleteMapping("/{orderId}")
      @ResponseStatus(HttpStatus.NO_CONTENT)
      public void deleteOrder(@PathVariable String orderId) {
            orderService.removeOrder(orderId);
      }

      //For admin use
      @GetMapping("/all")
      public List<OrderResponse> getOrdersOfAllUsers(){
          return orderService.getOrdersOfAllUsers();
      }

      //For admin use
      @PatchMapping("/status/{orderId}")
      public void updateOrderStatus(@PathVariable String orderId, @RequestParam String status){
             orderService.updateOrderStatus(orderId,status);
      }
}
