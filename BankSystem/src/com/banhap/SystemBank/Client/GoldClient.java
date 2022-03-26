package com.banhap.SystemBank.Client;

public class GoldClient extends Client{

    final private double commissionRatePercent = 0.3;
    final private double interestRatePercent = 0.1;

    public GoldClient(int idClient, String firstName, String lastName) {
        super(idClient, firstName, lastName, 2.0, 0.3);
    }

}
