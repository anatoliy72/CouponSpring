package com.banhap.SystemBank.Beans;

import com.banhap.SystemBank.Bank.Bank;
import com.banhap.SystemBank.Client.Client;

import java.util.List;

public class AutoUpdater implements Runnable {

    List<Client> clients;

    public AutoUpdater(List<Client> clients) {
        this.clients = clients;
    }

    @Override
    public void run() {

        while (true){

            System.out.println(Bank.getInstance().getFortune());
            for (Client client : clients) {
                client.autoUpdateAccount();
            }
            try {
                Thread.sleep(1000 * 10);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
