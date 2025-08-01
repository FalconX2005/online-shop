package uz.pdp.onlineshop.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.security.access.annotation.Secured;
import org.springframework.web.bind.annotation.*;
import uz.pdp.onlineshop.payload.ApiResult;
import uz.pdp.onlineshop.payload.request.CreateOrderRequest;
import uz.pdp.onlineshop.payload.response.OrderResponse;
import uz.pdp.onlineshop.service.OrderService;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {
    private final OrderService orderService;

    @GetMapping
    @Secured({"ADMIN","MANAGER","CLIENT"})
    public ApiResult<List<OrderResponse>> getAll(){
        return orderService.getAllOrders();
    }
    @Secured({"ADMIN","MANAGER","CLIENT"})
    @GetMapping("/{id}")
    public ApiResult<OrderResponse> getById(@PathVariable Long id){
        return orderService.getOrderById(id);
    }
    @Secured({"ADMIN","MANAGER","CLIENT"})
    @PostMapping("/create")
    public ApiResult<OrderResponse> create(@RequestBody CreateOrderRequest createOrderRequest){
        return orderService.createOrder(createOrderRequest);
    }
    @Secured({"ADMIN","MANAGER","CLIENT"})
    @PutMapping("/{id}")
    public ApiResult<OrderResponse> update(@PathVariable Long id, @RequestBody CreateOrderRequest createOrderRequest){
        return orderService.updateOrder(id, createOrderRequest);
    }
    @Secured({"ADMIN","MANAGER","CLIENT"})
    @DeleteMapping("/{id}")
    public ApiResult<OrderResponse> delete(@PathVariable Long id){
        return orderService.deleteOrder(id);
    }
    @Secured({"ADMIN","MANAGER"})
    @GetMapping("/customer/{email}")
    public ApiResult<List<OrderResponse>> getByCustomerEmail(@PathVariable String email){
        return orderService.findByEmail(email);
    }

}
