package com.example.ecommerce.auth.domain;

import com.example.ecommerce.user.domain.Address;
import com.example.ecommerce.user.domain.UserRole;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
@SQLDelete(sql = "UPDATE USERS SET deleted = true WHERE id = ?")
@Where(clause = " deleted = false")
@Entity
@Table(name = "USERS")
public class Users extends BaseEntity {

    @Column(name = "FIRST_NAME", nullable = false, length = 50)
    private String firstName;

    @Column(name = "LAST_NAME", nullable = false, length = 50)
    private String lastName;

    @OneToOne(fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "ADDRESS_ID")
    private Address address;

    @Enumerated(EnumType.STRING)
    @Builder.Default
    private com.example.ecommerce.user.domain.UserRole userRole = UserRole.ROLE_VISITOR;

    @Column(unique = true, nullable = false)
    private String username;

    @Column(nullable = false)
    private String password;
}

