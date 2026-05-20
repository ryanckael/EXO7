package org.exemple.exo4;

public class PlatCommande {
    private int id;
    private Plat plat;
    private Commande commande;
    private int quantite;

    public PlatCommande(int id, Plat plat, Commande commande, int quantite) {
        this.id = id;
        this.plat = plat;
        this.commande = commande;
        this.quantite = quantite;
    }

    public Plat getPlat() { return plat; }
    public int getQuantite() { return quantite; }
    public void setQuantite(int quantite) { this.quantite = quantite; }
}