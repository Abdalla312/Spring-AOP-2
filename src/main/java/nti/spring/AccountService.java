package nti.spring;

public interface AccountService {
    double withdraw(String role, double amount);

    double deposit(String role, double amount);

    double getBalance(String role);

    void invocationBypass();
}
