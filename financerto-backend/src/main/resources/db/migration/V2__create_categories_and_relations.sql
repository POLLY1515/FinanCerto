CREATE TABLE categories(
	id UUID PRIMARY KEY,
	name VARCHAR(50) NOT NULL,
	transaction_type VARCHAR(20) NOT NULL,
	user_id UUID NOT NULL,
	
	CONSTRAINT fk_categories_user
	FOREIGN KEY (user_id)
	REFERENCES users(id), 
	
	CONSTRAINT chk_categories_type
	CHECK(transaction_type IN ('INCOME', 'EXPENSE')
	)
);