package org.exemple.exo5;

public class BoissonCommande {
    private int id;
    private Boisson boisson;
    private int quantiteAchetee;

    public BoissonCommande(int id, Boisson boisson, int quantiteAchetee) {
        this.id = id;
        this.boisson = boisson;
        this.quantiteAchetee = quantiteAchetee;
    }

    public Boisson getBoisson() { return boisson; }
    public int getQuantiteAchetee() { return quantiteAchetee; }
}