package com.financerto.repositories;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.financerto.entities.Transaction;


public interface TransactionRepository extends JpaRepository<Transaction, UUID>{

}
