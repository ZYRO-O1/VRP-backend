package com.vehiclerent.model;

import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "wallets")
@Data
public class Wallet {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "owner_id")
    private User owner;

    private BigDecimal totalEarnings;
    private BigDecimal commissionDeducted;
    private BigDecimal withdrawableBalance;

    private LocalDateTime updatedAt;
}
