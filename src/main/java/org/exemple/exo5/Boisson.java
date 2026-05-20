package org.exemple.exo5;

public class Boisson {
    private int id;
    private String nom;
    private double quantiteValeur; // Ex: 1.5 ou 250
    private String quantiteUnite;   // Ex: "L" ou "ml"
    private double prixUnitaire;

    public Boisson(int id, String nom, double quantiteValeur, String quantiteUnite, double prixUnitaire) {
        this.id = id;
        this.nom = nom;
        this.quantiteValeur = quantiteValeur;
        this.quantiteUnite = quantiteUnite;
        this.prixUnitaire = prixUnitaire;
    }

    // Convertit le volume en Litres pour simplifier les calculs de la commande
    public double getVolumeEnLitres() {
        if (this.quantiteUnite.equalsIgnoreCase("ml")) {
            return this.quantiteValeur / 1000.0;
        }
        return this.quantiteValeur; // Si c'est déjà en "L"
    }

    public int getId() { return id; }
    public String getNom() { return nom; }
    public double getPrixUnitaire() { return prixUnitaire; }
}