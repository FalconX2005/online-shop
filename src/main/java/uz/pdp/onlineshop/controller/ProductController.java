package uz.pdp.onlineshop.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import uz.pdp.onlineshop.payload.ApiResult;
import uz.pdp.onlineshop.payload.request.ProductRequest;
import uz.pdp.onlineshop.payload.response.ProductResponse;
import uz.pdp.onlineshop.service.ProductService;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/product")
public class ProductController {

    private final ProductService productService;

    @GetMapping
    public ApiResult<List<ProductResponse>> getAll() {
        return productService.getAll();
    }

    @GetMapping("/{id}")
    public ApiResult<ProductResponse> getById(@PathVariable Long id) {
        return productService.getById(id);
    }

    @PostMapping("/add")
    public ApiResult<ProductResponse> create(@RequestBody ProductRequest productRequest) {
        return productService.addProduct(productRequest);
    }
    @PutMapping("/{id}")
    public ApiResult<ProductResponse> update(@PathVariable Long id
            , @RequestBody ProductRequest productRequest) {
        return productService.updateProduct(productRequest,id);
    }

    @DeleteMapping("/{id}")
    public ApiResult<ProductResponse> delete(@PathVariable Long id) {
        return productService.deleteProduct(id);
    }

}
