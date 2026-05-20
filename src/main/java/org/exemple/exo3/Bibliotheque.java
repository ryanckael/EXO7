package org.exemple.exo3;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.util.Comparator;

public class Bibliotheque {
    private int id;
    private String nom;
    private String adresse;
    private String ville;
    private List<Livre> livres;

    public Bibliotheque(int id, String nom, String adresse, String ville) {
        this.id = id;
        this.nom = nom;
        this.adresse = adresse;
        this.ville = ville;
        this.livres = new ArrayList<>();
    }

    // 1. Ajouter un livre
    public void ajouterLivre(Livre livre) {
        if (livre != null) {
            this.livres.add(livre);
        }
    }

    // 2. Retirer un livre par son id
    public void retirerLivreParId(int id) {
        for (int i = 0; i < livres.size(); i++) {
            if (livres.get(i).getId() == id) {
                livres.remove(i);
                break; // On sort de la boucle dès qu'on a trouvé et supprimé le livre
            }
        }
    }

    // 3. Obtenir les livres triés par titre croissant
    public List<Livre> obtenirLivresTriesParTitre() {
        List<Livre> triee = new ArrayList<>(this.livres);
        triee.sort(Comparator.comparing(Livre::getTitre));
        return triee;
    }

    // 4. Chercher par titre
    public List<Livre> chercherParTitre(String titre) {
        List<Livre> resultat = new ArrayList<>();
        for (Livre l : livres) {
            if (l.getTitre().toLowerCase().contains(titre.toLowerCase())) {
                resultat.add(l);
            }
        }
        return resultat;
    }

    // 5. Chercher par genre
    public List<Livre> chercherParGenre(GenreLivre genre) {
        List<Livre> resultat = new ArrayList<>();
        for (Livre l : livres) {
            if (l.getGenre() == genre) {
                resultat.add(l);
            }
        }
        return resultat;
    }

    // 6. Chercher par mot-clé dans le résumé
    public List<Livre> chercherParMotCleEnResume(String motCle) {
        List<Livre> resultat = new ArrayList<>();
        for (Livre l : livres) {
            if (l.getResume() != null && l.getResume().toLowerCase().contains(motCle.toLowerCase())) {
                resultat.add(l);
            }
        }
        return resultat;
    }

    // 7. Obtenir la liste des auteurs distincts
    public List<Auteur> obtenirAuteursDistincts() {
        List<Auteur> auteursDistincts = new ArrayList<>();
        for (Livre l : livres) {
            Auteur auteur = l.getAuteur();
            if (!auteursDistincts.contains(auteur)) {
                auteursDistincts.add(auteur);
            }
        }
        return auteursDistincts;
    }

    // 8. Obtenir l'ensemble des genres et le nombre de livres par genre
    public Map<GenreLivre, Integer> obtenirNombreLivresParGenre() {
        Map<GenreLivre, Integer> statistiques = new HashMap<>();

        // On initialise d'abord chaque genre à 0
        for (GenreLivre g : GenreLivre.values()) {
            statistiques.put(g, 0);
        }

        // On compte les livres présents pour chaque genre
        for (Livre l : livres) {
            GenreLivre g = l.getGenre();
            int compteurActuel = statistiques.get(g);
            statistiques.put(g, compteurActuel + 1);
        }
        return statistiques;
    }
}