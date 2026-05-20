package org.exemple.exo4;

public class Ingredient {
    public int id;
    public String nom;

    public Ingredient(int id, String nom) {
        this.id = id;
        this.nom = nom;
    }

    // Version simple pour le prof
    public boolean equals(Object obj) {
        if (obj instanceof Ingredient) {
            Ingredient autre = (Ingredient) obj;
            return this.id == autre.id;
        }
        return false;
    }
}