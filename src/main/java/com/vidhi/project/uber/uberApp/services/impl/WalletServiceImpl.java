package com.vidhi.project.uber.uberApp.services.impl;

import com.vidhi.project.uber.uberApp.entities.Ride;
import com.vidhi.project.uber.uberApp.entities.User;
import com.vidhi.project.uber.uberApp.entities.Wallet;
import com.vidhi.project.uber.uberApp.entities.WalletTransaction;
import com.vidhi.project.uber.uberApp.entities.enums.TransactionMethod;
import com.vidhi.project.uber.uberApp.entities.enums.TransactionType;
import com.vidhi.project.uber.uberApp.exeptions.ResourceNotFoundException;
import com.vidhi.project.uber.uberApp.repositories.WalletRepository;
import com.vidhi.project.uber.uberApp.services.WalletService;
import com.vidhi.project.uber.uberApp.services.WalletTransactionService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Service
@RequiredArgsConstructor
public class WalletServiceImpl implements WalletService {

    private final WalletRepository walletRepository;
    private final ModelMapper modelMapper;
    private final WalletTransactionService walletTransactionService;
    @Override
    @Transactional
    public Wallet addMoneyToWallet(User user, Double amount, String transactionId, Ride ride, TransactionMethod transactionMethod) {
        Wallet wallet=findByUser(user);
        wallet.setBalance(wallet.getBalance()+amount);
        WalletTransaction walletTransaction=WalletTransaction.builder()
                        .transactionId(transactionId)
                .ride(ride)
                .wallet(wallet)
                .transactionType(TransactionType.CREDIT)
                .transactionMethod(transactionMethod)
                .amount(amount)

        .build();

        walletTransactionService.createNewWalletTransaction(walletTransaction);
        return walletRepository.save(wallet);
    }

    @Override
    @Transactional
    public Wallet deductMoneyFromWallet(User user, Double amount, String transactionId, Ride ride, TransactionMethod transactionMethod) {
        Wallet wallet=findByUser(user);
        wallet.setBalance(wallet.getBalance()-amount);
        WalletTransaction walletTransaction=WalletTransaction.builder()
                .transactionId(transactionId)
                .ride(ride)
                .wallet(wallet)
                .transactionType(TransactionType.DEBIT)
                .transactionMethod(transactionMethod)
                .amount(amount)

                .build();
        return walletRepository.save(wallet);
    }

    @Override
    public void withdrawAllMyMoneyFromWallet() {

    }

    @Override
    public Wallet findWalletById(Long id) {
        return walletRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("wallet with this id not found"));
    }

    @Override
    public Wallet createNewWallet(User user) {
        Wallet wallet=new Wallet();
        wallet.setUser(user);
        return walletRepository.save(wallet);

    }

    @Override
    public Wallet findByUser(User user) {
        return walletRepository.findByUser(user).orElseThrow(()->new ResourceNotFoundException("wallet with this user not found"));
    }
}
