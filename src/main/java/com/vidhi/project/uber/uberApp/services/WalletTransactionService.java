package com.vidhi.project.uber.uberApp.services;

import com.vidhi.project.uber.uberApp.dto.WalletTransactionDto;
import com.vidhi.project.uber.uberApp.entities.WalletTransaction;

public interface WalletTransactionService {

    void createNewWalletTransaction(WalletTransaction walletTransaction);
}
