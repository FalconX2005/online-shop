package uz.pdp.onlineshop.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import uz.pdp.onlineshop.entity.Order;
import uz.pdp.onlineshop.entity.OrderItem;
import uz.pdp.onlineshop.entity.Product;
import uz.pdp.onlineshop.enums.OrderStatus;
import uz.pdp.onlineshop.exceptions.RestException;
import uz.pdp.onlineshop.payload.ApiResult;
import uz.pdp.onlineshop.payload.request.CreateOrderRequest;
import uz.pdp.onlineshop.payload.request.OrderItemRequest;
import uz.pdp.onlineshop.payload.response.OrderResponse;
import uz.pdp.onlineshop.repository.OrderItemRepository;
import uz.pdp.onlineshop.repository.OrderRepository;
import uz.pdp.onlineshop.repository.ProductRepository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;
    private final ProductRepository productRepository;

    public ApiResult<List<OrderResponse>> getAllOrders() {
        List<Order> orders = orderRepository.findAll();
        List<OrderResponse> resultList = new ArrayList<>();
        if (orders.isEmpty()) {
            throw RestException.error("Order not found");

        }
        for (Order order : orders) {
            OrderResponse build = OrderResponse.builder()
                    .id(order.getId())
                    .customerEmail(order.getCustomerEmail())
                    .customerName(order.getCustomerName())
                    .status(order.getStatus())
                    .totalAmount(order.getTotalAmount())
                    .orderDate(order.getOrderDate())
                    .build();
            resultList.add(build);
        }
        return ApiResult.success(resultList);
    }

    public ApiResult<OrderResponse> getOrderById(Long id) {
        Optional<Order> byId = orderRepository.findById(id);
        if (byId.isEmpty()) {
            throw  RestException.notFound("Order not found",id);
        }
        Order order = byId.get();
        return ApiResult.success(OrderResponse.builder()
                .id(order.getId())
                .status(order.getStatus())
                .customerEmail(order.getCustomerEmail())
                .customerName(order.getCustomerName())

                .totalAmount(order.getTotalAmount())
                .orderDate(order.getOrderDate())
                .build()
        );
    }

    public ApiResult<OrderResponse> createOrder(CreateOrderRequest request) {

        Order order = Order.builder()
                .customerEmail(request.getCustomerEmail())
                .customerName(request.getCustomerName())
                .orderDate(LocalDateTime.now())
                .status(request.getStatus())
                .build();


        List<OrderItem> orderItems = new ArrayList<>();
        BigDecimal totalAmount = BigDecimal.ZERO;

        for (OrderItemRequest orderItem : request.getOrderItems()) {
            Product product = productRepository.findById(orderItem.getProductId())
                    .orElseThrow(() -> RestException.notFound("Product not found",orderItem.getProductId()));

            if (product.getStock() < orderItem.getQuantity()) {
                throw RestException.badRequest("Omborda buncha mahsulot mavjud emas !!! ");
            }
            product.setStock(product.getStock() - orderItem.getQuantity());
            productRepository.save(product);

            OrderItem build = OrderItem.builder()
                    .order(order)
                    .product(product)
                    .quantity(orderItem.getQuantity())
                    .unitPrice(orderItem.getUnitPrice())
                    .build();
//            BigDecimal totalPrice=product.getPrice().multiply(orderItem.getUnitPrice());
            BigDecimal totalPrice = product.getPrice().multiply(BigDecimal.valueOf(orderItem.getQuantity()));
            build.setTotalPrice(totalPrice);

            totalAmount = totalAmount.add(totalPrice);
            orderItems.add(build);
        }
        order.setTotalAmount(totalAmount);
        order.setOrderItems(orderItems);
        Order save = orderRepository.save(order);
        orderItemRepository.saveAll(orderItems);
        return ApiResult.success(OrderResponse.builder()
                .id(save.getId())
                .orderDate(save.getOrderDate())
                .totalAmount(save.getTotalAmount())
                .customerName(save.getCustomerName())
                .customerEmail(save.getCustomerEmail())
                .status(save.getStatus())
                .build()
        );
    }


    @Transactional
    public ApiResult<OrderResponse> updateOrder(Long orderId, CreateOrderRequest request) {


        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> RestException.notFound("Order not found ",orderId));


        for (OrderItem oldItem : order.getOrderItems()) {
            Product product = oldItem.getProduct();
            product.setStock(product.getStock() + oldItem.getQuantity());
            productRepository.save(product);
        }


        order.getOrderItems().clear();


        order.setCustomerName(request.getCustomerName());
        order.setCustomerEmail(request.getCustomerEmail());
        order.setOrderDate(LocalDateTime.now());
        order.setStatus(OrderStatus.PENDING);

        BigDecimal totalAmount = BigDecimal.ZERO;
        List<OrderItem> newItems = new ArrayList<>();


        for (OrderItemRequest itemRequest : request.getOrderItems()) {

            Product product = productRepository.findById(itemRequest.getProductId())
                    .orElseThrow(() -> RestException.notFound("Product not found",itemRequest.getProductId()));

            Integer quantity = itemRequest.getQuantity();

            if (product.getStock() < quantity) {
                throw RestException.badRequest("Omborda mahsulot yetarli emas");
            }


            product.setStock(product.getStock() - quantity);
            productRepository.save(product);

            BigDecimal unitPrice = product.getPrice();
            BigDecimal totalPrice = unitPrice.multiply(BigDecimal.valueOf(quantity));

            OrderItem item = new OrderItem();
            item.setOrder(order);
            item.setProduct(product);
            item.setQuantity(quantity);
            item.setUnitPrice(unitPrice);
            item.setTotalPrice(totalPrice);

            newItems.add(item);
            totalAmount = totalAmount.add(totalPrice);
        }

        order.setTotalAmount(totalAmount);
        order.getOrderItems().addAll(newItems);

        Order result = orderRepository.save(order);
        return ApiResult.success(OrderResponse.builder()
                .status(result.getStatus())
                .orderDate(result.getOrderDate())
                .customerName(result.getCustomerName())
                .customerEmail(result.getCustomerEmail())
                .id(result.getId())
                .totalAmount(result.getTotalAmount())
                .build());
    }

    public ApiResult<OrderResponse> deleteOrder(Long orderId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() ->RestException.notFound("Order not found",orderId));


        for (OrderItem item : order.getOrderItems()) {
            Product product = item.getProduct();
            product.setStock(product.getStock() + item.getQuantity());
            productRepository.save(product);
        }
        orderRepository.delete(order);

        return ApiResult.success(OrderResponse.builder()
                .id(order.getId())
                .customerName(order.getCustomerName())
                .totalAmount(order.getTotalAmount())
                .customerEmail(order.getCustomerEmail())
                .orderDate(order.getOrderDate())
                .status(order.getStatus())
                .build()
        );
    }
    public ApiResult<List<OrderResponse>> findByEmail(String email ){
        List<Order> customers = orderRepository.findByCustomerEmail((email));
        if (customers.isEmpty()) {
            throw RestException.notFound("Order not found",email);
        }
        List<OrderResponse> orderResponses = (List<OrderResponse>) customers.stream().map(order
                -> OrderResponse.builder()
                .id(order.getId())
                .customerName(order.getCustomerName())
                .customerEmail(order.getCustomerEmail())
                .status(order.getStatus())
                .orderDate(order.getOrderDate()).build()
        );
        return ApiResult.success(orderResponses);
    }
}
