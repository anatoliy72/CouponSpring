package com.banhap.SystemBank.Client;


public class RegularClient extends Client {


    public RegularClient(int idClient, String firstName, String lastName) {
        super(idClient, firstName, lastName, 3.0, 0.1);
    }

    public void draw(){
        //System.out.println(Art.REGULAR);
    }

    @Override
    public String toString() {
        return "RegularClient{} " + super.toString();
    }
}
