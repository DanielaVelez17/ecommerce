package com.icodeap.ecommerce.infrastructure.entry_points.rest_api;

import com.icodeap.ecommerce.domain.model.product.Product;
import com.icodeap.ecommerce.domain.model.stock.Stock;
import com.icodeap.ecommerce.domain.usecase.stock.StockUseCase;
import com.icodeap.ecommerce.domain.usecase.stock.ValidateStockUseCase;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@Controller
@RequestMapping("/admin/products/stock")
@Slf4j
public class StockController {

    private final StockUseCase stockUseCase;
    private final ValidateStockUseCase validateStockUseCase;

    public StockController(StockUseCase stockUseCase, ValidateStockUseCase validateStockUseCase) {
        this.stockUseCase = stockUseCase;
        this.validateStockUseCase = validateStockUseCase;
    }

    @GetMapping("/{id}")
    public String show(@PathVariable Integer id, Model model){
        Product product = new Product();
        product.setId(id);
        List<Stock> stocks = stockUseCase.getStockByProduct(product);
        model.addAttribute("stocks", stocks);
        model.addAttribute("idproduct", id);
        return "admin/stock/show";
    }

    @GetMapping("/create-unit-product/{id}")
    public String create(@PathVariable Integer id, Model model){
        model.addAttribute("idproduct", id);

        return "admin/stock/create";
    }

    @PostMapping("/save-unit-product")
    public String save(Stock stock, @RequestParam("idproduct") Integer idproduct){
        stock.setDateCreated(LocalDateTime.now());
        stock.setDescription("inventario");
        Product product = new Product();
        product.setId(idproduct);
        stock.setProduct(product);
        stockUseCase.saveStock(validateStockUseCase.calculateBalance(stock));
        return "redirect:/admin/products/show";

    }


}
