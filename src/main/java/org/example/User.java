package org.example;

public class User {
   private Adress adress;

    public User(Adress adress) {
        this.adress = adress;
    }

    public User() {
    }

    public Adress getAdress() {
        return adress;
    }

    public void setAdress(Adress adress) {
        this.adress = adress;
    }
}
