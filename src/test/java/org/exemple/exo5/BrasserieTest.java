package org.exemple.exo5;

import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Map;
import static org.junit.jupiter.api.Assertions.*;

public class BrasserieTest {

    @Test
    public void testVolumeCommandeEnLitres() {
        Client c = new Client(1, "Ranaivo", "Jean", "0341122233");
        Commande cmd = new Commande(1, LocalDateTime.now(), c);

        Boisson coca = new Boisson(10, "Coca Cola", 1.5, "L", 5000.0);
        Boisson fanta = new Boisson(11, "Fanta Orange", 250.0, "ml", 2000.0);

        cmd.ajouterBoisson(coca, 1);  // 1.5L
        cmd.ajouterBoisson(fanta, 1); // 0.25L

        // 1.5 + 0.25 = 1.75 Litres au total
        assertEquals(1.75, cmd.getVolumeTotalLitres());
    }

    @Test
    public void testRecherchesEtOperateurs() {
        Brasserie brasserie = new Brasserie();

        // Ajout de boissons pour le test
        Boisson b1 = new Boisson(1, "THB Fresh", 330, "ml", 3500);
        Boisson b2 = new Boisson(2, "Coca Zero", 500, "ml", 3000);
        brasserie.ajouterBoisson(b1);
        brasserie.ajouterBoisson(b2);

        // Ajout de clients avec différents opérateurs
        Client c1 = new Client(1, "Rakoto", "Andry", "0340011122", "andry@gmail.com"); // Orange
        Client c2 = new Client(2, "Razafy", "Sitraka", "0321122233");                  // Airtel
        brasserie.ajouterClient(c1);
        brasserie.ajouterClient(c2);

        // 1. Test recherche boisson (insensible à la casse)
        ArrayList<Boisson> resultatsBoisson = brasserie.rechercherBoissons("fresh");
        assertEquals(1, resultatsBoisson.size());
        assertEquals("THB Fresh", resultatsBoisson.get(0).getNom());

        // 2. Test recherche client
        ArrayList<Client> resultatsClient = brasserie.rechercherClients("Andry");
        assertEquals(1, resultatsClient.size());

        // 3. Test des statistiques d'opérateurs téléphoniques
        Map<String, Integer> stats = brasserie.compterClientsParOperateur();
        assertEquals(1, stats.get("Orange"));
        assertEquals(1, stats.get("Airtel"));
        assertEquals(0, stats.get("Yas"));
    }
}