package com.vidhi.project.uber.uberApp.strategies.impl;

import com.vidhi.project.uber.uberApp.entities.Driver;
import com.vidhi.project.uber.uberApp.entities.Payment;
import com.vidhi.project.uber.uberApp.entities.Rider;
import com.vidhi.project.uber.uberApp.entities.enums.PaymentStatus;
import com.vidhi.project.uber.uberApp.entities.enums.TransactionMethod;
import com.vidhi.project.uber.uberApp.repositories.PaymentRepository;
import com.vidhi.project.uber.uberApp.services.PaymentService;
import com.vidhi.project.uber.uberApp.services.WalletService;
import com.vidhi.project.uber.uberApp.strategies.PaymentStrategy;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Service
@RequiredArgsConstructor
@Transactional
public class WalletPaymentStrategy implements PaymentStrategy {

    private final WalletService walletService;
    private final PaymentRepository paymentRepository;
    @Override
    public void processPayment(Payment payment) {

        Driver driver=payment.getRide().getDriver();
        Rider rider=payment.getRide().getRider();
        walletService.deductMoneyFromWallet(rider.getUser(), payment.getAmount(), null,payment.getRide(), TransactionMethod.RIDE);
        double driverCut= payment.getAmount()*(1-PLATFORM_COMMISSSION);
        walletService.addMoneyToWallet(driver.getUser(), driverCut,null,payment.getRide(),TransactionMethod.RIDE);
        payment.setPaymentStatus(PaymentStatus.CONFIRMED);
        paymentRepository.save(payment);


    }
}
