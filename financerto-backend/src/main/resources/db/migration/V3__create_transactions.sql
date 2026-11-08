CREATE TABLE transactions(

	id UUID PRIMARY KEY,
	description VARCHAR(40) NOT NULL, 
	amount DECIMAL (10, 2) NOT NULL,
	transaction_type  VARCHAR(20)  NOT NULL,
	transaction_date DATE NOT NULL,
	user_id UUID NOT NULL,
	category_id UUID NOT NULL,
	
	CONSTRAINT fk_transactions_user
	FOREIGN KEY (user_id)
	REFERENCES users(id), 
	
	CONSTRAINT fk_transactions_category
	FOREIGN KEY (category_id)
	REFERENCES categories(id)
)

