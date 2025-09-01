package com.icodeap.ecommerce.infrastructure.driven_adapters.jpa_repository.DBO;

import com.icodeap.ecommerce.domain.model.orderProduct.OrderProduct;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "ordersproducts")
public class OrderProductDBO {
    @EmbeddedId
    private OrderProductPK pk;
    private Integer quantity;

    public OrderProductDBO(OrderProductPK pk, Integer quantity) {
        this.pk = pk;
        this.quantity = quantity;
    }

    public OrderProductDBO() {
    }

    public static OrderProductDBO fromDomain(OrderProduct orderProduct) {
        return new OrderProductDBO(
                new OrderProductPK(OrderDBO.fromDomain(orderProduct.getOrder()), ProductDBO.fromDomain(orderProduct.getProduct())
                ),
                orderProduct.getQuantity());
    }

    public OrderProduct toDomain() {
        return new OrderProduct(this.pk.getProductDBO().toDomain(), this.quantity, this.pk.getOrderDBO().toDomain());
    }


}
