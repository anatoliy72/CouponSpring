package com.banhap.phase_1;

import java.util.ArrayList;
import java.util.List;

public final class Bank {

    private static Bank instance;
    private final int MAX_SIZE = 100;
    private String name;
    List<Client> clientsList = new ArrayList<>();
    static double  totalCommission;


    public static Bank getInstance() {
        if (instance == null){
            instance = new Bank();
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
        WriteToLog(newClient.getIdClient(), "Client added", newClient.getFortune());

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
        System.out.println(Constants.NOT_IMPLEMENTED_YET);
        return null;
    }

    public List<Client> getClients(){
        System.out.println(Constants.NOT_IMPLEMENTED_YET);
        return null;
    }

    public double getFortune(){
        System.out.println(Constants.NOT_IMPLEMENTED_YET);
        return 0;
    }

    public String getName(){
        System.out.println(Constants.NOT_IMPLEMENTED_YET);
        return "Not implement yet";
    }

    public static double getTotalCommission(){
        System.out.println(Constants.NOT_IMPLEMENTED_YET);
        return 0;
    }

    public void startAccountUpdater(){

        System.out.println(Constants.NOT_IMPLEMENTED_YET);

    }

    public static void updateTotalCommission(double totalCommission){
        System.out.println(Constants.NOT_IMPLEMENTED_YET);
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
        System.out.println(Constants.NOT_IMPLEMENTED_YET);
    }

    private void WriteToLog(int accountId, String messageLog, double balance) {
        Logger.getInstance();
        Log log = new Log(accountId, messageLog, balance);
        Logger.addLog(log);
    }

}
