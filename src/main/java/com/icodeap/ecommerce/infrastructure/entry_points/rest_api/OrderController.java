package com.icodeap.ecommerce.infrastructure.entry_points.rest_api;

import com.icodeap.ecommerce.domain.model.itemCart.ItemCart;
import com.icodeap.ecommerce.domain.model.order.Order;
import com.icodeap.ecommerce.domain.model.orderProduct.OrderProduct;
import com.icodeap.ecommerce.domain.model.stock.Stock;
import com.icodeap.ecommerce.domain.model.user.User;
import com.icodeap.ecommerce.domain.usecase.OrderProduct.OrderProductUseCase;
import com.icodeap.ecommerce.domain.usecase.itemCart.CartUseCase;
import com.icodeap.ecommerce.domain.usecase.order.OrderUseCase;
import com.icodeap.ecommerce.domain.usecase.product.ProductUseCase;
import com.icodeap.ecommerce.domain.usecase.stock.StockUseCase;
import com.icodeap.ecommerce.domain.usecase.stock.ValidateStockUseCase;
import com.icodeap.ecommerce.domain.usecase.user.UserUseCase;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/user/order")
@Slf4j //Logs
public class OrderController {

    private final CartUseCase cartUseCase;
    private final UserUseCase userUseCase;
    private final ProductUseCase productUseCase;
    private final OrderUseCase orderUseCase;
    private final OrderProductUseCase orderProductUseCase;
    private final StockUseCase stockUseCase;
    private final ValidateStockUseCase validateStock;

    public OrderController(CartUseCase cartUseCase, UserUseCase userUseCase, ProductUseCase productUseCase, OrderUseCase orderUseCase, OrderProductUseCase orderProductUseCase, StockUseCase stockUseCase, ValidateStockUseCase validateStock) {
        this.cartUseCase = cartUseCase;
        this.userUseCase = userUseCase;
        this.productUseCase = productUseCase;
        this.orderUseCase = orderUseCase;
        this.orderProductUseCase = orderProductUseCase;
        this.stockUseCase = stockUseCase;
        this.validateStock = validateStock;
    }

    @GetMapping("/sumary-order")
    public String showSumaryOrder(Model model){
        User user = userUseCase.findById(1);
        model.addAttribute("cart", cartUseCase.getItemCarts());
        model.addAttribute("total", cartUseCase.getTotalCart());
        model.addAttribute("user", user);
        return "user/sumaryorder";
    }

    @GetMapping("/create-order")
    public String createOrder(){
        log.info("create order...");
        //Obtener usuario temporal
        User user = userUseCase.findById(1);
        //Order
        Order order = new Order();
        order.setDateCreated(LocalDateTime.now());
        order.setUser(user);
        order = orderUseCase.createOrder(order);

        //OrderProduct
        List<OrderProduct> orderProducts = new ArrayList<>();

        //Itemcart->OrderProduct
        for (ItemCart itemCart : cartUseCase.getItemCarts()){
            orderProducts.add(new OrderProduct(productUseCase.getProductById(itemCart.getIdProduct()),itemCart.getQuantity(), order));
        }

        //Guardar
        orderProducts.forEach(
                op-> {
                    orderProductUseCase.create(op);
                    Stock stock = new Stock();
                    stock.setDateCreated(LocalDateTime.now());
                    stock.setProduct(op.getProduct());
                    stock.setDescription("venta");
                    stock.setUnitIn(0);
                    stock.setUnitOut(op.getQuantity());
                    stockUseCase.saveStock(validateStock.calculateBalance(stock));
                }
        );
        //Vaciar el carrito
        cartUseCase.removeAllItemsCart();
        return "redirect:/home";
    }
}
