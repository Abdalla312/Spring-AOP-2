package nti.spring;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
@Qualifier("AccountService2")
public class AccountServiceImpl2 implements AccountService {

    private double balance = 1000.0;

    @Override
    @RequireAuth(role = "ADMIN")
    public double withdraw(String role, double amount) {
        if (amount > balance){
            throw new IllegalArgumentException("Insufficient funds");
        }
            balance = -amount;
        return balance;
    }

    @Override
    @RequireAuth
    public double deposit(String role, double amount) {
        balance =+ amount;

        System.out.println("Deposit called");
//        throw new IllegalStateException();
        return balance;
    }

    @RequireAuth(role = "ADMIN")
    public double getBalance(String role){
        return balance;
    }

    public void invocationBypass(){
        System.out.println(getBalance("USER"));
    }

}
