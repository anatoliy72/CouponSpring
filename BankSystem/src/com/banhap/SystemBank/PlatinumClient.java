package com.banhap.SystemBank;

public class PlatinumClient extends  Client{


    public PlatinumClient(int idClient, String firstName, String lastName) {
        super(idClient, firstName, lastName, 1.0, 0.5   );
    }

    @Override
    public String toString() {
        return "PlatinumClient{} " + super.toString();
    }


}
