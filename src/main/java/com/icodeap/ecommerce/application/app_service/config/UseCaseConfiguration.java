package com.icodeap.ecommerce.application.app_service.config;

import com.icodeap.ecommerce.domain.model.order.gateway.OrderRepository;
import com.icodeap.ecommerce.domain.model.orderProduct.gateway.OrderProductRepository;
import com.icodeap.ecommerce.domain.model.product.gateway.ProductRepository;
import com.icodeap.ecommerce.domain.model.stock.gateway.StockRepository;
import com.icodeap.ecommerce.domain.model.user.gateway.FileRepository;
import com.icodeap.ecommerce.domain.model.user.gateway.UserRepository;
import com.icodeap.ecommerce.domain.usecase.OrderProduct.OrderProductUseCase;
import com.icodeap.ecommerce.domain.usecase.itemCart.CartUseCase;
import com.icodeap.ecommerce.domain.usecase.order.OrderUseCase;
import com.icodeap.ecommerce.domain.usecase.product.ProductUseCase;
import com.icodeap.ecommerce.domain.usecase.stock.StockUseCase;
import com.icodeap.ecommerce.domain.usecase.stock.ValidateStockUseCase;
import com.icodeap.ecommerce.domain.usecase.user.UserUseCase;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;
import org.springframework.context.annotation.ScopedProxyMode;
import org.springframework.web.context.WebApplicationContext;

@Configuration
public class UseCaseConfiguration {
    @Bean
    public ProductUseCase productUseCase(ProductRepository productRepository, UserRepository userRepository, FileRepository fileRepository){
        return new ProductUseCase(productRepository, userRepository, fileRepository);
    }

    @Bean
    public StockUseCase stockUseCase(StockRepository stockRepository){
        return new StockUseCase(stockRepository);
    }

    @Bean
    public ValidateStockUseCase validateStock(StockRepository stockRepository){
        return new ValidateStockUseCase(stockRepository);
    }

    @Bean
    public OrderUseCase orderUseCase(OrderRepository orderRepository){
        return new OrderUseCase(orderRepository);
    }

    @Bean
    public OrderProductUseCase orderProductUseCase(OrderProductRepository orderProductRepository){
        return new OrderProductUseCase(orderProductRepository);
    }

    @Bean
    @Scope(value = WebApplicationContext.SCOPE_SESSION, proxyMode = ScopedProxyMode.TARGET_CLASS) //Para que no funcione con el patron Singleton (como es por defecto un Bean), para que el carrito sea a nivel de sesion
    public CartUseCase cartService(){
        return new CartUseCase();
    }

    @Bean
    public UserUseCase userUseCase(UserRepository userRepository){
        return new UserUseCase(userRepository);
    }
}
