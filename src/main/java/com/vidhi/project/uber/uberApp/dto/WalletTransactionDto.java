package com.vidhi.project.uber.uberApp.dto;

import com.vidhi.project.uber.uberApp.entities.Ride;
import com.vidhi.project.uber.uberApp.entities.Wallet;
import com.vidhi.project.uber.uberApp.entities.enums.TransactionMethod;
import com.vidhi.project.uber.uberApp.entities.enums.TransactionType;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Data
@Builder
public class WalletTransactionDto {

    private Long id;

    private Double amount;


    private TransactionType transactionType;

    private TransactionMethod transactionMethod;


    private RideDto ride;


    private LocalDateTime timeStamp;


    private WalletDto wallet;

    private String transactionId;
}
