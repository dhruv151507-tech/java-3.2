
package com.example;
import jakarta.persistence.*;

@Entity
public class Account {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private int id;
    private String name;
    private double balance;
    public void setBalance(double b){ this.balance=b; }
    public double getBalance(){ return balance; }
}
