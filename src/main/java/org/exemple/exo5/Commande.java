package org.exemple.exo5;

import java.time.LocalDateTime;
import java.util.ArrayList;

public class Commande {
    private int id;
    private LocalDateTime dateHeure;
    private Client client;
    private ArrayList<BoissonCommande> listeBoissons = new ArrayList<>();

    public Commande(int id, LocalDateTime dateHeure, Client client) {
        this.id = id;
        this.dateHeure = dateHeure;
        this.client = client;
    }

    public void ajouterBoisson(Boisson b, int qte) {
        BoissonCommande bc = new BoissonCommande(listeBoissons.size() + 1, b, qte);
        listeBoissons.add(bc);
    }

    // Calcule les litres totaux de cette commande
    public double getVolumeTotalLitres() {
        double totalLitres = 0;
        for (int i = 0; i < listeBoissons.size(); i++) {
            BoissonCommande bc = listeBoissons.get(i);
            totalLitres = totalLitres + (bc.getBoisson().getVolumeEnLitres() * bc.getQuantiteAchetee());
        }
        return totalLitres;
    }

    public int getId() { return id; }
    public Client getClient() { return client; }
}