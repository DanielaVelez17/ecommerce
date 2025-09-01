package com.icodeap.ecommerce.domain.usecase.product;

import com.icodeap.ecommerce.domain.model.product.Product;
import com.icodeap.ecommerce.domain.model.product.gateway.ProductRepository;
import com.icodeap.ecommerce.domain.model.user.User;
import com.icodeap.ecommerce.domain.model.user.gateway.FileRepository;
import com.icodeap.ecommerce.domain.model.user.gateway.UserRepository;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDateTime;

public class ProductUseCase {
    private  final ProductRepository productRepository;
    private final UserRepository userRepository;
    private final FileRepository fileRepository;

    public ProductUseCase(ProductRepository productRepository, UserRepository userRepository, FileRepository fileRepository) {
        this.productRepository = productRepository;
        this.userRepository = userRepository;
        this.fileRepository = fileRepository;
    }

    public Iterable<Product> getProducts(){
        return productRepository.getProducts();
    }

    public Iterable<Product> getProductsByUser(User user){
        return productRepository.getProductsByUser(user);
    }

    public Product getProductById(Integer id){
        return productRepository.getProductById(id);
    }

    public Product saveProduct(Product product, MultipartFile multipartFile) throws IOException {
        if (product.getId()==null){
            product.setDateCreated(LocalDateTime.now());
            product.setDataUpdated(LocalDateTime.now());
            User user = userRepository.getUserById(1);
            product.setUser(user);
            product.setImage(fileRepository.upload(multipartFile));
            return productRepository.saveProduct(product);
        } else {
            Product productDB = productRepository.getProductById(product.getId());
            if (multipartFile.isEmpty()){
                product.setImage(productDB.getImage());
            } else {
                if (!productDB.getImage().equals("default.jpg")){
                    fileRepository.delete(productDB.getImage());
                }
                product.setImage(fileRepository.upload(multipartFile));
            }
            product.setCode(productDB.getCode());
            product.setUser(productDB.getUser());
            product.setDateCreated(productDB.getDateCreated());
            product.setDataUpdated(LocalDateTime.now());
            return productRepository.saveProduct(product);
        }

    }

    public void deleteProductById(Integer id){
        productRepository.deleteProductById(id);
    }
}
