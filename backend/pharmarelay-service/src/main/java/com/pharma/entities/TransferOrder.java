package com.pharma.entities;

import java.time.LocalDateTime;
import java.math.BigDecimal;

import com.pharma.enums.OrderStatus;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "transfer_orders")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TransferOrder extends BaseEntity {

    @Column(nullable = false)
    private Long inventoryId;

    @Column(nullable = false)
    private Long sellerPharmacyId;

    @Column(nullable = false)
    private Long buyerPharmacyId;

    private Long distributorId;

    @Column(nullable = false)
    private Integer quantity;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal discountedPrice;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal totalAmount;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private OrderStatus status = OrderStatus.PENDING;

    private LocalDateTime requestDate;

    private LocalDateTime approvalDate;

    private LocalDateTime deliveryDate;

    private String rejectionReason;

    @PrePersist
    public void onCreate() {
        requestDate = LocalDateTime.now();
    }
}