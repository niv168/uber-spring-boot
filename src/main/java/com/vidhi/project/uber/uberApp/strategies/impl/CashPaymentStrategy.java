package com.vidhi.project.uber.uberApp.strategies.impl;

import com.vidhi.project.uber.uberApp.entities.Driver;
import com.vidhi.project.uber.uberApp.entities.Payment;
import com.vidhi.project.uber.uberApp.entities.Wallet;
import com.vidhi.project.uber.uberApp.entities.enums.PaymentStatus;
import com.vidhi.project.uber.uberApp.entities.enums.TransactionMethod;
import com.vidhi.project.uber.uberApp.repositories.PaymentRepository;
import com.vidhi.project.uber.uberApp.services.PaymentService;
import com.vidhi.project.uber.uberApp.services.WalletService;
import com.vidhi.project.uber.uberApp.strategies.PaymentStrategy;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class CashPaymentStrategy implements PaymentStrategy {

    private final WalletService walletService;
    private final PaymentRepository paymentRepository;
    @Override
    public void processPayment(Payment payment) {
        Driver driver=payment.getRide().getDriver();
        Wallet driverWallet=walletService.findByUser(driver.getUser());
        double platformCommission= payment.getAmount() * PLATFORM_COMMISSSION;
        walletService.deductMoneyFromWallet(driver.getUser(), platformCommission,null ,payment.getRide() , TransactionMethod.RIDE );
        payment.setPaymentStatus(PaymentStatus.CONFIRMED);
        paymentRepository.save(payment);
    }
}
