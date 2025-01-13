package com.fontys.dimsumrestaurant.persistence.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "AddressEntity")
public class AddressEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private long id;

    @Column(name = "postcode")
    private String postcode;

    @Column(name = "city")
    private String city;

    @Column(name = "streetname")
    private String streetname;

    @Column(name = "streetnumber")
    private long streetnumber;

    @OneToOne(mappedBy = "addressEntity")
    private UserEntity userEntity; // Inverse side of the one-to-one relationship with UserEntity
}

