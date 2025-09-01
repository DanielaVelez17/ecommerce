package com.icodeap.ecommerce.infrastructure.driven_adapters.jpa_repository.DBO;

import jakarta.persistence.Embeddable;
import jakarta.persistence.FetchType;
import jakarta.persistence.ManyToOne;
import lombok.Data;

@Data
@Embeddable
public class OrderProductPK {
    @ManyToOne(fetch = FetchType.LAZY)
    private OrderDBO orderDBO;
    @ManyToOne(fetch = FetchType.LAZY)
    private ProductDBO productDBO;

    public OrderProductPK(OrderDBO orderDBO, ProductDBO productDBO) {
        this.orderDBO = orderDBO;
        this.productDBO = productDBO;
    }

    public OrderProductPK() {
    }
}
