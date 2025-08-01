package uz.pdp.onlineshop.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.security.access.annotation.Secured;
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

    @Secured({"ADMIN","MANAGER","CLIENT"})
    @GetMapping
    public ApiResult<List<ProductResponse>> getAll() {
        return productService.getAll();
    }

    @Secured({"ADMIN","MANAGER","CLIENT"})
    @GetMapping("/{id}")
    public ApiResult<ProductResponse> getById(@PathVariable Long id) {
        return productService.getById(id);
    }

    @Secured({"ADMIN","MANAGER"})
    @PostMapping("/add")
    public ApiResult<ProductResponse> create(@RequestBody ProductRequest productRequest) {
        return productService.addProduct(productRequest);
    }
    @Secured({"ADMIN","MANAGER"})
    @PutMapping("/{id}")
    public ApiResult<ProductResponse> update(@PathVariable Long id
            , @RequestBody ProductRequest productRequest) {
        return productService.updateProduct(productRequest,id);
    }
    @Secured({"ADMIN","MANAGER"})
    @DeleteMapping("/{id}")
    public ApiResult<ProductResponse> delete(@PathVariable Long id) {
        return productService.deleteProduct(id);
    }

}
