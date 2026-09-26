package com.vidhi.project.uber.uberApp.strategies;


import com.vidhi.project.uber.uberApp.entities.enums.PaymentMethod;
import com.vidhi.project.uber.uberApp.strategies.impl.CashPaymentStrategy;
import com.vidhi.project.uber.uberApp.strategies.impl.WalletPaymentStrategy;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class PaymentStrategyManager {

    private final WalletPaymentStrategy walletPaymentStrategy;
    private final CashPaymentStrategy cashPaymentStrategy;
    public PaymentStrategy paymentStrategy(PaymentMethod paymentMethod){
        return switch (paymentMethod){
            case CASH -> cashPaymentStrategy;
            case WALLET -> walletPaymentStrategy;
            default -> throw new RuntimeException("invalid payment method");
        };
    }
}
