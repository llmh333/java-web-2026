package org.hit.backend.domain.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hit.backend.constant.enums.OrderStatus;
import org.hit.backend.domain.entity.common.DateAuditing;

import java.math.BigDecimal;
import java.util.List;

@Entity
@Table(name = "orders")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Order extends DateAuditing {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @Column(unique = true, nullable = false, updatable = false)
    private String orderCode;

    @Column(nullable = false)
    private BigDecimal totalAmount;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private OrderStatus status;

    @Column(columnDefinition = "TEXT", nullable = false)
    private String shippingAddress;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<OrderDetail> orderDetails;

    @PrePersist
    public void generateOrderCode() {
        if (this.orderCode == null) {
            String shortId = java.util.UUID.randomUUID().toString().substring(0, 8).toUpperCase();
            this.orderCode = "ORD-" + shortId;
        }
    }
}
