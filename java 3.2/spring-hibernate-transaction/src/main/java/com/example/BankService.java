
package com.example;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import jakarta.persistence.*;

@Service
public class BankService {
    @PersistenceContext EntityManager em;

    @Transactional
    public void transfer(int fromId,int toId,double amount){
        Account a=em.find(Account.class,fromId);
        Account b=em.find(Account.class,toId);
        a.setBalance(a.getBalance()-amount);
        b.setBalance(b.getBalance()+amount);
    }
}
