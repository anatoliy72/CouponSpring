package com.banhap.SystemBank.Bank;

import com.banhap.SystemBank.Beans.AutoUpdater;
import com.banhap.SystemBank.Client.Client;
import com.banhap.SystemBank.Constants.Constants;
import com.banhap.SystemBank.Logger.Log;
import com.banhap.SystemBank.Logger.Logger;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Bank {

    private static Bank instance = null;
    private final int MAX_SIZE = 100;
    private String name = "John Bryce Bank";
    List<Client> clientsList = new ArrayList<>();
    static double  totalCommission;


    public static Bank getInstance() {
        if (instance == null){
            synchronized (Bank.class) {
                if (instance == null) {
                    instance = new Bank();
                }
            }
        }
        return instance;
    }

    public void addClient(Client newClient){

        if (clientsList.contains(newClient)){
            System.out.println(Constants.CLIENT_ALREADY_EXIST);
            return;
        }
        if (clientsList.size() > MAX_SIZE){
            System.out.println("there is no space for new client");
            return;
        }
        clientsList.add(newClient);
        WriteToLog(newClient.getIdClient(), String.format("Client %s added",newClient.getFullName()), newClient.getFortune());
    }

    public void removeClient(Client client){
        if (!clientsList.contains(client)){
            System.out.println(Constants.CLIENT_DOES_NOT_EXISTS);
            return;
        }
        clientsList.remove(client);
        WriteToLog(client.getIdClient(), "Client removed", client.getFortune());
    }


    public Client findClientById(int clientId){
        List<Client> clientList = clientsList.stream().filter(client -> (client.getIdClient() == clientId)).collect(Collectors.toList());
        for (Client client: clientList) {
            return client;
        }
        return null;
    }

    public List<Client> getClients(){
        return clientsList;
    }

    public double getFortune(){
        int sum = 0;
        for (Client client : clientsList) {
            if (client != null) {
                sum += client.getFortune();
            }
        }
        return sum;
    }

    public String getName(){
        return name;
    }

    public static double getTotalCommission(){
        System.out.println("getTotalCommission");
        return totalCommission;
    }

    public void startAccountUpdater(){
        System.out.println("startAccountUpdater");
        Thread thread = new Thread(new AutoUpdater(clientsList));
        thread.start();
    }

    public static void updateTotalCommission(double commission){
        System.out.println("updateTotalCommission");
        totalCommission +=commission;
    }

    @Override
    public String toString() {
        return "Bank{" +
                "MAX_SIZE=" + MAX_SIZE +
                ", name='" + name + '\'' +
                ", clientsList=" + clientsList +
                ", totalCommission=" + totalCommission +
                '}';
    }

    public void viewLogs(){
        System.out.println("Bank.viewLogs ----->");
        //System.out.println(Constants.NOT_IMPLEMENTED_YET);
    }

    private void WriteToLog(int accountId, String messageLog, double balance) {

        Log log = new Log(accountId, messageLog, balance);
        Logger.getInstance().addLog(log);
    }

}
