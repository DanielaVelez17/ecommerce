package com.icodeap.ecommerce.infrastructure.driven_adapters.jpa_repository.DBO;

import com.icodeap.ecommerce.domain.model.product.Product;
import com.icodeap.ecommerce.domain.model.user.User;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "products")
@Data
//@NoArgsConstructor
public class ProductDBO {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) //Automática e incrementa de a 1
    private Integer id;
    private String code;
    private String name;
    private String description;
    private String image;
    private BigDecimal price;

    private LocalDateTime dateCreated;
    private LocalDateTime dataUpdated;

    @ManyToOne //Porque es foránea a la tabla de Users
    @JoinColumn(name = "user_id", referencedColumnName = "id", nullable = false)
    private UserDBO userDBO; //UserEntity porque no debemos mezclar las clases de modelo con las clases de persistencia

    public ProductDBO() {
    }

    public ProductDBO(Integer id, String code, String name, String description, String image, BigDecimal price, LocalDateTime dateCreated, LocalDateTime dataUpdated, UserDBO userDBO) {
        this.id = id;
        this.code = code;
        this.name = name;
        this.description = description;
        this.image = image;
        this.price = price;
        this.dateCreated = dateCreated;
        this.dataUpdated = dataUpdated;
        this.userDBO = userDBO;
    }

    public static ProductDBO fromDomain(Product product) {
        return new ProductDBO(product.getId(), product.getCode(), product.getName(), product.getDescription(), product.getImage(), product.getPrice(), product.getDateCreated(), product.getDataUpdated(), UserDBO.fromDomain(product.getUser() != null ? product.getUser(): new User()));
    }

    public Product toDomain() {
        return new Product(this.id, this.code, this.name, this.description, this.image, this.price, this.dateCreated, this.dataUpdated, this.userDBO != null ? this.userDBO.toDomain(): null);
    }
}
