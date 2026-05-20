package org.exemple.exo1;

public class Main {

    public static void main(String[] args) {

        Client client1 = new Client(1, "Ryan");
        Client client2 = new Client(2, "Jean");

        Compte compte1 = new Compte(1001, client1, 1000);
        Compte compte2 = new Compte(1002, client2, 500);

        compte1.deposer(200);

        compte1.retirer(100);

        compte1.virer(300, compte2);

        compte1.consulterSolde();
        compte2.consulterSolde();
    }
}