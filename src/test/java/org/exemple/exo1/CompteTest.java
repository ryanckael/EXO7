package org.exemple.exo1;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CompteTest {

    @Test
    public void testDepot() {

        Client client = new Client(1, "Ryan");

        Compte compte = new Compte(1001, client, 1000);

        compte.deposer(500);

        assertEquals(1500, compte.getSolde());
    }

    @Test
    public void testRetrait() {

        Client client = new Client(1, "Ryan");

        Compte compte = new Compte(1001, client, 1000);

        compte.retirer(300);

        assertEquals(700, compte.getSolde());
    }

    @Test
    public void testVirement() {

        Client client1 = new Client(1, "Ryan");
        Client client2 = new Client(2, "Jean");

        Compte compte1 = new Compte(1001, client1, 1000);
        Compte compte2 = new Compte(1002, client2, 500);

        compte1.virer(200, compte2);

        assertEquals(800, compte1.getSolde());
        assertEquals(700, compte2.getSolde());
    }

    @Test
    public void testFondsInsuffisants() {

        Client client = new Client(1, "Ryan");

        Compte compte = new Compte(1001, client, 100);

        Exception exception = assertThrows(
                IllegalArgumentException.class,
                () -> compte.retirer(500)
        );

        assertEquals("Fonds insuffisants", exception.getMessage());
    }
}