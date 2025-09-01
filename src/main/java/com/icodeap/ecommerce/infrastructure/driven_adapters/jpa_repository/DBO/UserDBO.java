package com.icodeap.ecommerce.infrastructure.driven_adapters.jpa_repository.DBO;

import com.icodeap.ecommerce.domain.model.user.User;
import com.icodeap.ecommerce.domain.model.user.UserType;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "users")
@Data
//@NoArgsConstructor
public class UserDBO {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) //Automática e incrementa de a 1
    private Integer id;
    private String username;
    private String firstName;
    private String lastName;
    private String email;
    private String address;
    private String cellphone;
    private String password;
    @Enumerated(EnumType.STRING) //Porque es un enum
    private UserType userType;
    private LocalDateTime dateCreated;

    public UserDBO(Integer id, String username, String firstName, String lastName, String email, String address, String cellphone, String password, UserType userType, LocalDateTime dateCreated) {
        this.id = id;
        this.username = username;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.address = address;
        this.cellphone = cellphone;
        this.password = password;
        this.userType = userType;
        this.dateCreated = dateCreated;
    }

    public UserDBO() {
    }

    public static UserDBO fromDomain(User user) {
        return new UserDBO(user.getId(), user.getUsername(), user.getFirstName(), user.getLastName(), user.getEmail(), user.getAddress(), user.getCellphone(), user.getPassword(), user.getUserType(), user.getDateCreated());
    }

    public User toDomain() {
        return new User(this.id, this.username, this.firstName, this.lastName, this.email, this.address, this.cellphone, this.password, this.userType, this.dateCreated);
    }
}
