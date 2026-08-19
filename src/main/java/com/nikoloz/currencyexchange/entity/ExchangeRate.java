package com.nikoloz.currencyexchange.entity;
import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;

@Entity
@Table(name = "exchange_rates")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class ExchangeRate {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String currency;

    @Column(nullable = false, precision = 10, scale = 4)
    private BigDecimal buyRate;

    @Column(nullable = false, precision = 10, scale = 4)
    private BigDecimal sellRate;
}
