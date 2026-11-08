package com.financerto.services;

import org.springframework.stereotype.Service;

import com.financerto.entities.Transaction;
import com.financerto.repositories.TransactionRepository;

@Service
public class TransactionService {
	
	private final TransactionRepository transactionRepository;
	
	public TransactionService(TransactionRepository transactionRepository) {
		this.transactionRepository = transactionRepository;
	}
	
	
	public Transaction salvar(Transaction transaction) {
		return transactionRepository.save(transaction);
	}

}
