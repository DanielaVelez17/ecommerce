package com.icodeap.ecommerce.infrastructure.driven_adapters.jpa_repository.DBO;

import com.icodeap.ecommerce.domain.model.stock.Stock;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import java.time.LocalDateTime;

@Entity
@Table(name="stock")
//@NoArgsConstructor
@Data
public class StockDBO {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private LocalDateTime dateCreated;
    private Integer unitIn;
    private Integer unitOut;
    private String description;
    private Integer balance;
    @ManyToOne
    @OnDelete(action = OnDeleteAction.CASCADE) //Para que cuando elimine un producto, elimine de stock todos los registros con ese producto
    private ProductDBO productDBO;

    public StockDBO(Integer id, LocalDateTime dateCreated, Integer unitIn, Integer unitOut, String description, Integer balance, ProductDBO productDBO) {
        this.id = id;
        this.dateCreated = dateCreated;
        this.unitIn = unitIn;
        this.unitOut = unitOut;
        this.description = description;
        this.balance = balance;
        this.productDBO = productDBO;
    }

    public StockDBO() {
    }

    public static StockDBO fromDomain(Stock stock) {
        return new StockDBO(stock.getId(), stock.getDateCreated(), stock.getUnitIn(), stock.getUnitOut(), stock.getDescription(), stock.getBalance(), ProductDBO.fromDomain(stock.getProduct()));
    }

    public Stock toDomain() {
        return new Stock(this.id, this.dateCreated, this.unitIn, this.unitOut, this.description, this.balance, this.productDBO != null ? this.productDBO.toDomain(): null);
    }
}
