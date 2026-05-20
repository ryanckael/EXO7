package org.exemple.exo1;

public class Compte {

    private int numero;
    private Client client;
    private double solde;

    public Compte(int numero, Client client, double soldeInitial) {

        if (soldeInitial < 0) {
            throw new IllegalArgumentException("Le solde ne peut pas être négatif");
        }

        this.numero = numero;
        this.client = client;
        this.solde = soldeInitial;
    }

    public void deposer(double montant) {

        if (montant <= 0) {
            throw new IllegalArgumentException("Montant invalide");
        }

        solde += montant;
    }

    public void retirer(double montant) {

        if (montant <= 0) {
            throw new IllegalArgumentException("Montant invalide");
        }

        if (montant > solde) {
            throw new IllegalArgumentException("Fonds insuffisants");
        }

        solde -= montant;
    }

    public void virer(double montant, Compte autreCompte) {

        retirer(montant);
        autreCompte.deposer(montant);
    }

    public void consulterSolde() {
        System.out.println("Solde actuel : " + solde);
    }

    public double getSolde() {
        return solde;
    }
}