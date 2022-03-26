package com.banhap.SystemBank.Client;

import com.banhap.SystemBank.Account.Account;
import com.banhap.SystemBank.Bank.Bank;
import com.banhap.SystemBank.Exceptions.WithdrawException;
import com.banhap.SystemBank.Logger.Log;
import com.banhap.SystemBank.Logger.Logger;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public abstract class Client {

    private static final int MAX_SIZE = 5;

    private int idClient;
    private String firstName;
    private String lastName;
    private List<Account> accounts = new ArrayList<>();
    private double commissionRate;
    private double interestRate;

    public double getCommissionRate() {
        return commissionRate;
    }

    public void setCommissionRate(double commissionRate) {
        this.commissionRate = commissionRate;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public Client(int idClient, String firstName, String lastName, double commissionRate, double interestRate) {
        this.idClient = idClient;
        this.firstName = firstName;
        this.lastName = lastName;
        this.commissionRate = commissionRate;
        this.interestRate = interestRate;
    }

    @Override
    public boolean equals(Object otherClient) {
        if (this == otherClient) return true;
        if (otherClient == null || getClass() != otherClient.getClass()) return false;
        Client client = (Client) otherClient;
        return idClient == client.idClient;
    }

    @Override
    public int hashCode() {
        return Objects.hash(idClient);
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    @Override
    public String toString() {
        return "Client{" +
                "idClient=" + idClient +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", commissionRate=" + commissionRate +
                ", interestRate=" + interestRate +
                '}';
    }

    public int getIdClient() {
        return idClient;
    }

    public void addAccount(Account account) {
        for (Account accountExisting : accounts) {
            if (accountExisting.getAccountId() == account.getAccountId()) {
                WriteToLog(account.getAccountId(), String.format("Account id %s already exist", account.getAccountId()), account.getBalance());
                return;
            }
            if (accounts.size() > MAX_SIZE) {
                WriteToLog(account.getAccountId(), "There is no space for new account", 0);
                return;
            }
        }
        accounts.add(account);
        WriteToLog(account.getAccountId(), String.format("Account %s added successfully", account.getAccountId()), account.getBalance());
    }

    public void removeAccount(Account account) {
        for (Account accountExisting : accounts) {
            if (accountExisting.equals(account)) {
                accounts.remove(account);
                WriteToLog(account.getAccountId(), String.format("Account %s removed successfully", account.getAccountId()), account.getBalance());
            }
        }
        System.out.println("Not implement yet");
    }

    public Account findAccountById(int id) {

        for (Account account : accounts) {
            if (account.getAccountId() == id) {
                return account;
            }
        }
        return null;
    }

    public void deposit(Account account, double amount) {
        if (findAccountById(account.getAccountId()) == null) {
            WriteToLog(account.getAccountId(), String.format("Account id %s does not exist", account.getAccountId()), account.getBalance());
            return;
        }
        double accountCommission = calculateCommission(amount, this.commissionRate);
        account.setBalance(account.getBalance() + amount - accountCommission);
        Bank.updateTotalCommission(accountCommission);
    }

    public void withdraw(Account account, double amount) throws WithdrawException {

        if (findAccountById(account.getAccountId()) == null) {
            WriteToLog(account.getAccountId(), String.format("Account id %s does not exist", account.getAccountId()), account.getBalance());
            return;
        }
        double accountCommission = calculateCommission(amount, this.commissionRate);
        if (account.getBalance() - (amount + accountCommission) < 0) {
            throw new WithdrawException(this.idClient, account.getBalance(), amount);
        }

        for (Account currentAccount : accounts) {
            if (currentAccount.equals(account)) {
                account.setBalance(account.getBalance() - (amount + accountCommission));
                Bank.updateTotalCommission(accountCommission);
                WriteToLog(account.getAccountId(), String.format("withdraw successfully for account id %d", account.getAccountId()), account.getBalance());
                return;
            }
        }
    }

    public void autoUpdateAccount() {
        //System.out.println("Before");
        //System.out.println(accounts);

        for (Account acc : accounts) {
            double interest = acc.getBalance() * interestRate / 100;
            acc.setBalance(acc.getBalance() + interest);
            //WriteToLog(acc.getAccountId(), "Interest Update", acc.getBalance());
        }
        //System.out.println("After");
        //System.out.println(accounts);
    }

    public String getFullName() {
        return String.format(" %s %s ", getFirstName(), getLastName());
    }

    public void fullReport() {
        System.out.printf("client Id: %d, name %s, commissionRate :%f,  interestRate : %f, client type :%s%n",
                idClient, getFullName(), getCommissionRate(), getInterestRate(), getClass().getSimpleName());

    }

    public double getFortune() {
        double summ = 0;

        for (Account account : accounts) {
            summ += account.getBalance();
        }
        return summ;
    }

    private double calculateCommission(double amount, double commissionRate) {
        return amount + commissionRate / 100;
    }

    private void WriteToLog(int accountId, String messageLog, double balance) {
        Logger.getInstance();
        Log log = new Log(accountId, messageLog, balance);
        Logger.addLog(log);
    }

}
