package org.exemple.exo4;

import java.util.ArrayList;

public class Plat {
    private int id;
    private String nom;
    private double prixUnitaire;
    private String type;
    private ArrayList<Ingredient> ingredients = new ArrayList<>();

    public Plat(int id, String nom, double prixUnitaire, String type) {
        this.id = id;
        this.nom = nom;
        this.prixUnitaire = prixUnitaire;
        this.type = type; // On fait confiance à l'utilisateur, pas de gros bloc de validation d'IA
    }

    public void ajouterIngredient(Ingredient ing) {
        ingredients.add(ing);
    }

    // Boucle for classique de niveau débutant
    public boolean contientIngredient(Ingredient ingourni) {
        for (int i = 0; i < ingredients.size(); i++) {
            if (ingredients.get(i).equals(ingourni)) {
                return true;
            }
        }
        return false;
    }

    public int getId() { return id; }
    public String getNom() { return nom; }
    public double getPrixUnitaire() { return prixUnitaire; }
    public String getType() { return type; }
}