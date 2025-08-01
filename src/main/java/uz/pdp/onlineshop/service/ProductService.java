package uz.pdp.onlineshop.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import uz.pdp.onlineshop.entity.Product;
import uz.pdp.onlineshop.exceptions.RestException;
import uz.pdp.onlineshop.payload.ApiResult;
import uz.pdp.onlineshop.payload.request.ProductRequest;
import uz.pdp.onlineshop.payload.response.ProductResponse;
import uz.pdp.onlineshop.repository.ProductRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ProductService {
    private final ProductRepository productRepository;

    public ApiResult<List<ProductResponse>> getAll() {
        List<ProductResponse> resultList = new ArrayList<>();

        List<Product> all = productRepository.findAll();
        if (all.isEmpty()) {
            throw RestException.error("Products not found");
        }
        for (Product product : all) {

            ProductResponse build = ProductResponse.builder()
                    .name(product.getName())
                    .price(product.getPrice())
                    .id(product.getId())
                    .stock(product.getStock())
                    .category(product.getCategory())
                    .isActive(product.getIsActive())
                    .createdAt(product.getCreated().toLocalDateTime())
                    .build();
            resultList.add(build);
        }
        return ApiResult.success(resultList);
    }

    public ApiResult<ProductResponse> getById(Long id) {
        Optional<Product> byId = productRepository.findById(id);
        if (!byId.isPresent()) {
            throw RestException.notFound("Product not found ", id);
        }
        Product product = byId.get();
        ProductResponse result = ProductResponse.builder()
                .name(product.getName())
                .price(product.getPrice())
                .id(product.getId())
                .stock(product.getStock())
                .category(product.getCategory())
                .isActive(product.getIsActive())
                .createdAt(product.getCreated().toLocalDateTime())
                .build();

        return ApiResult.success(result);
    }

    @Transactional
    public ApiResult<ProductResponse> addProduct(ProductRequest productRequest) {
        Product build = Product.builder()
                .name(productRequest.getName())
                .price(productRequest.getPrice())
                .category(productRequest.getCategory())
                .isActive(productRequest.getIsActive())
                .stock(productRequest.getStock()).build();
        Product product = productRepository.save(build);
        return ApiResult.success(ProductResponse.builder()
                .id(product.getId())
                .isActive(product.getIsActive())
                .price(product.getPrice())
                .createdAt(product.getCreated().toLocalDateTime())
                .name(product.getName())
                .category(product.getCategory())
                .stock(product.getStock())
                .build()
        );
    }

    public ApiResult<ProductResponse> deleteProduct(Long id) {
        Optional<Product> byId = productRepository.findById(id);
        if (!byId.isPresent()) {
            throw RestException.notFound("Product Not found ", id);
        }
        Product product = byId.get();
        productRepository.delete(product);
        return ApiResult.success(ProductResponse.builder()
                .name(product.getName())
                .isActive(product.getIsActive())
                .category(product.getCategory())
                .id(product.getId())
                .stock(product.getStock())
                .price(product.getPrice())
                .createdAt(product.getCreated().toLocalDateTime())
                .build()
        );
    }

    public ApiResult<ProductResponse> updateProduct(ProductRequest productRequest, Long id) {
        Optional<Product> byId = productRepository.findById(id);
        if (!byId.isPresent()) {
            throw RestException.notFound("Product Not found ", id);

        }
        Product product = byId.get();
        product.setName(productRequest.getName());
        product.setPrice(productRequest.getPrice());
        product.setCategory(productRequest.getCategory());
        product.setIsActive(productRequest.getIsActive());
        product.setStock(productRequest.getStock());
        Product save = productRepository.save(product);

        return ApiResult.success(ProductResponse.builder()
                .id(product.getId())
                .price(product.getPrice())
                .name(product.getName())
                .stock(product.getStock())
                .category(product.getCategory())
                .createdAt(product.getCreated().toLocalDateTime())
                .isActive(product.getIsActive())
                .build()
        );
    }
}
