package org.exemple.exo2;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ProduitTest {

    @Test
    public void testBaisserPrix(){

        Produit p = new Produit(
                1,
                "PC",
                "Gaming",
                1000,
                Categorie.ORDINATEUR
        );

        p.baisserPrix(10);

        assertEquals(900, p.getPrix());
    }
}