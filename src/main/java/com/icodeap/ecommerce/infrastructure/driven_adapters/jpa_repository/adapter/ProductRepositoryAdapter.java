package com.icodeap.ecommerce.infrastructure.driven_adapters.jpa_repository.adapter;

import com.icodeap.ecommerce.domain.model.product.Product;
import com.icodeap.ecommerce.domain.model.product.gateway.ProductRepository;
import com.icodeap.ecommerce.domain.model.user.User;
import com.icodeap.ecommerce.infrastructure.driven_adapters.jpa_repository.DBO.ProductDBO;
import com.icodeap.ecommerce.infrastructure.driven_adapters.jpa_repository.DBO.UserDBO;
import com.icodeap.ecommerce.infrastructure.driven_adapters.jpa_repository.repository.IProductRepository;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

//Adaptador
@Repository
public class ProductRepositoryAdapter implements ProductRepository {
    private final IProductRepository productRepository;

    public ProductRepositoryAdapter(IProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public Iterable<Product> getProducts() {
        List<Product> products = new ArrayList<>();
        productRepository.findAll().forEach(dbo -> products.add(dbo.toDomain()));
        return products;
    }

    @Override
    public Iterable<Product> getProductsByUser(User user) {
        UserDBO userDBO = UserDBO.fromDomain(user);
        List<Product> products = new ArrayList<>();
        productRepository.findByUserDBO(userDBO).forEach(dbo -> products.add(dbo.toDomain()));
        return products;
    }

    @Override
    public Product getProductById(Integer id) {
        return productRepository.findById(id).get().toDomain();
    }

    @Override
    public Product saveProduct(Product product) {
        ProductDBO productDBO = productRepository.save(ProductDBO.fromDomain(product));
        return productDBO.toDomain();
    }

    @Override
    public void deleteProductById(Integer id) {
        productRepository.deleteById(id);
    }
}
