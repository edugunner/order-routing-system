package com.edugunner.fixgateway.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "orders")
@IdClass(OrderId.class)
@Getter
@Setter
public class Order implements Serializable {

    @Id
    @Column(name = "cl_ord_id", length = 50, nullable = false)
    private String clOrdId;

    @Id
    @Column(name = "sender_comp_id", length = 30, nullable = false)
    private String senderCompId;

    @Column(name = "target_comp_id", length = 30)
    private String targetCompId;

    @Column(name = "symbol", length = 15, nullable = false)
    private String symbol;

    @Column(name = "side", length = 1, nullable = false)
    private String side;

    @Column(name = "quantity", nullable = false)
    private Integer quantity;

    @Column(name = "price", precision = 18, scale = 4, nullable = false)
    private BigDecimal price;

    @Column(name = "ord_type", length = 1, nullable = false)
    private String ordType;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", length = 30, nullable = false)
    private OrderStatus status;

    @Column(name = "rejection_reason", length = 255)
    private String rejectionReason;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @PrePersist
    public void prePersist() {
        LocalDateTime now = LocalDateTime.now();
        this.createdAt = now;
        this.updatedAt = now;
    }

    @PreUpdate
    public void preUpdate() {
        this.updatedAt = LocalDateTime.now();
    }
}
