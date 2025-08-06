package com.example.entity;

import javax.persistence.*;
import java.util.List;

@Entity
@Table(name = "account")
public class Account {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "name")  // Map to DB column 'name'
    private String name;

    @OneToMany(mappedBy = "account", cascade = CascadeType.ALL)
    private List<TransactionEntity> transactions;

    // Getters and Setters
    public int getId() {
    	return id; 
    	}
    
    public void setId(int id) {
    	this.id = id; 
    	}

    public String getName() { 
    	return name;
    	}  //
    public void setName(String name) {
    	this.name = name; 
    	} 

    public List<TransactionEntity> getTransactions() { 
    	return transactions; 
    	}
    public void setTransactions(List<TransactionEntity> transactions) {
    	this.transactions = transactions; 
    	}
}
