package com.banhap.SystemBank.Exceptions;


import java.time.LocalDate;

public class WithdrawException extends Exception{
    public WithdrawException(int clientId, double balance, double amount) {

        super(String.format("\nNo Enough money," +
                "\n" + "Withdraw is not allowed for client id : %o" +
                "\n" +"balance : %f " +
                "\n" +"amount : %f , " +
                "\n" +"on  : %s", clientId, balance, amount, LocalDate.now().toString()));
    }
}