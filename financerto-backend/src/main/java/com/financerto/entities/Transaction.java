package com.financerto.entities;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

import com.financerto.enuns.Type;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name= "transactions")
public class Transaction {
	
	@Id
	@GeneratedValue(strategy = GenerationType.UUID)
	private UUID id;
	
	@Column(name = "description", nullable = false, length = 40)
	private String description;
	
	@Column(name = "amount", nullable = false)
	private BigDecimal amount;
	
	@Enumerated(EnumType.STRING)
	@Column(name = "transaction_type" , nullable = false)
	private Type transactionType;
	
	@Column(name = "transaction_date", nullable = false)
	private LocalDate date;
	
	@ManyToOne
	@JoinColumn(name = "user_id", nullable = false)
	private User user;
	
	@ManyToOne
	@JoinColumn(name = "category_id" , nullable = false)
	private Category category;
	
	public Transaction(String description, BigDecimal amount, Type transactionType, LocalDate date) {
		this.description = description;
		this.amount = amount;
		this.transactionType = transactionType;
		this.date = (date != null) ? date : LocalDate.now();
	}
	

}
