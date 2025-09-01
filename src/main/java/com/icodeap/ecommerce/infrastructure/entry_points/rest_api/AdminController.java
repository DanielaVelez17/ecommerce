package com.icodeap.ecommerce.infrastructure.entry_points.rest_api;

import com.icodeap.ecommerce.domain.model.product.Product;
import com.icodeap.ecommerce.domain.model.user.User;
import com.icodeap.ecommerce.domain.usecase.product.ProductUseCase;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/admin")
public class AdminController {
    private final ProductUseCase productUseCase;

    public AdminController(ProductUseCase productUseCase) {
        this.productUseCase = productUseCase;
    }

    @GetMapping
    public String home(Model model){
        User user = new User();
        user.setId(1);
        Iterable<Product> products = productUseCase.getProductsByUser(user);
        model.addAttribute("products", products);
        return "admin/home";
    }
}
