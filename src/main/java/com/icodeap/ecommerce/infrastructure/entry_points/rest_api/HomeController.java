package com.icodeap.ecommerce.infrastructure.entry_points.rest_api;

import com.icodeap.ecommerce.domain.model.stock.Stock;
import com.icodeap.ecommerce.domain.usecase.product.ProductUseCase;
import com.icodeap.ecommerce.domain.usecase.stock.StockUseCase;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/home")
public class HomeController {
    private final ProductUseCase productUseCase;
    private final StockUseCase stockUseCase;

    public HomeController(ProductUseCase productUseCase, StockUseCase stockUseCase) {
        this.productUseCase = productUseCase;
        this.stockUseCase = stockUseCase;
    }

    @GetMapping
    public String home(Model model){
        model.addAttribute("products", productUseCase.getProducts());
        return "home";
    }

    @GetMapping("/product-detail/{id}")
    public String productDetail(@PathVariable Integer id, Model model){
        List<Stock> stocks = stockUseCase.getStockByProduct(productUseCase.getProductById(id));
        Integer lastBalance = stocks.get(stocks.size()-1).getBalance();
        model.addAttribute("product", productUseCase.getProductById(id));
        model.addAttribute("stock", lastBalance);
        return "user/productdetail";
    }
}
