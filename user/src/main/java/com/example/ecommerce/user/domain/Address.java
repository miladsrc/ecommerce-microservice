package com.example.ecommerce.user.domain;


import com.example.ecommerce.auth.domain.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;

@Getter
@Setter
@SuperBuilder
@SQLDelete(sql = "UPDATE ADDRESS SET deleted = true WHERE id = ?")
@Where(clause = " deleted = false")
@Entity(name = "ADDRESS")
public class Address extends BaseEntity {

    @Column(
            name = "CITY"
    )
    private String city;

    @Column(
            name = "ZIP_CODE")
    private String zipCode;

    public Address() {
        super();
    }
}
