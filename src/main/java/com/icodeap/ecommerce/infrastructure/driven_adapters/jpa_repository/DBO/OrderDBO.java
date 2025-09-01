package com.icodeap.ecommerce.infrastructure.driven_adapters.jpa_repository.DBO;

import com.icodeap.ecommerce.domain.model.order.Order;
import com.icodeap.ecommerce.domain.model.user.User;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.ArrayList;

@Entity
@Table(name = "orders")
@Data
public class OrderDBO {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) //Automática e incrementa de a 1
    private Integer id;
    private LocalDateTime dateCreated;
    @ManyToOne
    private UserDBO user;

    public OrderDBO(Integer id, LocalDateTime dateCreated, UserDBO user) {
        this.id = id;
        this.dateCreated = dateCreated;
        this.user = user;
    }

    public OrderDBO() {
    }

    public static OrderDBO fromDomain(Order order) {
        return new OrderDBO(order.getId(), order.getDateCreated(), UserDBO.fromDomain(order.getUser() != null ? order.getUser(): new User()));
    }

    public Order toDomain() {
        return new Order(this.id, this.dateCreated, new ArrayList<>(), this.user != null ? this.user.toDomain(): null);
    }
}
