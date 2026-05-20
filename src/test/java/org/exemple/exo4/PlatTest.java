package org.exemple.exo4;

import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.*;

public class PlatTest {

    @Test
    public void testPlatEtIngredients() {
        Plat burger = new Plat(1, "Burger", 10.0, "résistance");
        Ingredient pain = new Ingredient(5, "Pain");
        Ingredient viande = new Ingredient(6, "Viande");

        burger.ajouterIngredient(pain);

        // Vérifications simples
        assertTrue(burger.contientIngredient(pain));
        assertFalse(burger.contientIngredient(viande));
    }

    @Test
    public void testCommandePrix() {
        Client c = new Client(1, "Nom", "Prenom", "0123");
        Commande cmd = new Commande(1, LocalDate.now(), c);

        Plat pizza = new Plat(2, "Pizza", 12.0, "résistance");
        Plat coca = new Plat(3, "Coca", 3.0, "boisson");

        cmd.ajouterPlat(pizza, 2); // 24.0
        cmd.ajouterPlat(coca, 1);  // 3.0

        assertEquals(27.0, cmd.getPrixTotal());
        assertEquals(3.0, cmd.getPrixTotalParType("boisson"));
        assertEquals(pizza, cmd.getPlatLePlusCher());
    }
}