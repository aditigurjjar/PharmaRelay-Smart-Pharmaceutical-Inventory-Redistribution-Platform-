package com.pharma.entities;


import java.time.LocalDate;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "pharmacies")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Pharmacy extends BaseEntity {

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id",
                nullable = false,
                unique = true)
    private User user;

    @Column(nullable = false)
    private String pharmacyName;

    @Column(nullable = false)
    private String ownerName;

    @Column(nullable = false, unique = true)
    private String licenseNumber;

    private LocalDate licenseExpiryDate;

    private String licenseDocument;

    private String gstNumber;

    @Column(nullable = false)
    private String address;

    @Column(nullable = false, length = 15)
    private String contactNumber;
}
