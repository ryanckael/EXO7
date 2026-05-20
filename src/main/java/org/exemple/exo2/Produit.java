package org.exemple.exo2;

public class Produit {

    private int id;
    private String nom;
    private String description;
    private double prix;
    private Categorie categorie;

    public Produit(int id, String nom, String description,
                   double prix, Categorie categorie) {

        if(prix < 0){
            throw new IllegalArgumentException("Prix invalide");
        }

        this.id = id;
        this.nom = nom;
        this.description = description;
        this.prix = prix;
        this.categorie = categorie;
    }

    public void baisserPrix(double pourcentage){

        prix = prix - (prix * pourcentage / 100);
    }

    public double getPrix() {
        return prix;
    }
}