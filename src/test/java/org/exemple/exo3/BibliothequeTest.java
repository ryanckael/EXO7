package org.exemple.exo3;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.List;
import java.util.Map;

public class BibliothequeTest {

    private Bibliotheque maBibliotheque;
    private Auteur auteur1;
    private Auteur auteur2;

    @BeforeEach
    public void setUp() {
        auteur1 = new Auteur(1, "J.K.", "Rowling", "J.K. Rowling", "31/07/1965", "F", "Royaume-Uni");
        auteur2 = new Auteur(2, "Agatha", "Christie", "Agatha Christie", "15/09/1890", "F", "Royaume-Uni");

        maBibliotheque = new Bibliotheque(1, "Ma Bibliothèque", "12 rue de la Gare", "Paris");

        Livre l1 = new Livre(101, "Harry Potter 1", 320, "1997", "Un jeune garçon sorcier.", GenreLivre.ACTION, auteur1);
        Livre l2 = new Livre(102, "Ils étaient dix", 220, "1939", "Dix personnes sur une île.", GenreLivre.POLICIER, auteur2);
        Livre l3 = new Livre(103, "Le Crime de l'Orient-Express", 250, "1934", "Un meurtre dans un train.", GenreLivre.POLICIER, auteur2);

        maBibliotheque.ajouterLivre(l1);
        maBibliotheque.ajouterLivre(l2);
        maBibliotheque.ajouterLivre(l3);
    }

    @Test
    public void testRecherches() {
        // Test recherche titre
        List<Livre> parTitre = maBibliotheque.chercherParTitre("Harry");
        assertEquals(1, parTitre.size());

        // Test recherche genre
        List<Livre> parGenre = maBibliotheque.chercherParGenre(GenreLivre.POLICIER);
        assertEquals(2, parGenre.size());

        // Test recherche résumé (insensible à la casse)
        List<Livre> parResume = maBibliotheque.chercherParMotCleEnResume("SORCIER");
        assertEquals(1, parResume.size());
    }

    @Test
    public void testAuteursEtStatistiques() {
        // Test auteurs distincts
        List<Auteur> auteurs = maBibliotheque.obtenirAuteursDistincts();
        assertEquals(2, auteurs.size());

        // Test de la Map des statistiques
        Map<GenreLivre, Integer> stats = maBibliotheque.obtenirNombreLivresParGenre();
        assertEquals(2, stats.get(GenreLivre.POLICIER));
        assertEquals(1, stats.get(GenreLivre.ACTION));
        assertEquals(0, stats.get(GenreLivre.ROMANCE));
    }

    @Test
    public void testSuppression() {
        maBibliotheque.retirerLivreParId(101);
        List<Livre> resultat = maBibliotheque.chercherParTitre("Harry Potter 1");
        assertTrue(resultat.isEmpty());
    }
}