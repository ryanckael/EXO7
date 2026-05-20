package org.exemple.exo4;

import java.time.LocalDate;
import java.util.ArrayList;

public class Commande {
    private int id;
    private LocalDate dateCommande;
    private Client client;
    private ArrayList<PlatCommande> listePlats = new ArrayList<>();

    public Commande(int id, LocalDate dateCommande, Client client) {
        this.id = id;
        this.dateCommande = dateCommande;
        this.client = client;
    }

    public void ajouterPlat(Plat p, int qte) {
        // Si le plat y est déjà, on change juste la quantité
        for (int i = 0; i < listePlats.size(); i++) {
            if (listePlats.get(i).getPlat().getId() == p.getId()) {
                int ancienneQte = listePlats.get(i).getQuantite();
                listePlats.get(i).setQuantite(ancienneQte + qte);
                return;
            }
        }
        // Sinon on ajoute un nouveau PlatCommande
        PlatCommande pc = new PlatCommande(listePlats.size() + 1, p, this, qte);
        listePlats.add(pc);
    }

    public boolean estVide() {
        return listePlats.isEmpty();
    }

    public ArrayList<PlatCommande> getPlatsCommandes() {
        return this.listePlats;
    }

    public double getPrixTotal() {
        double total = 0;
        for (int i = 0; i < listePlats.size(); i++) {
            PlatCommande pc = listePlats.get(i);
            total = total + (pc.getPlat().getPrixUnitaire() * pc.getQuantite());
        }
        return total;
    }

    public void combinerAvec(Commande autre) {
        if (autre == null) return;
        ArrayList<PlatCommande> platsAutre = autre.getPlatsCommandes();
        for (int i = 0; i < platsAutre.size(); i++) {
            this.ajouterPlat(platsAutre.get(i).getPlat(), platsAutre.get(i).getQuantite());
        }
    }

    public double getPrixTotalParType(String typeRecherche) {
        double total = 0;
        for (int i = 0; i < listePlats.size(); i++) {
            Plat p = listePlats.get(i).getPlat();
            if (p.getType().equals(typeRecherche)) {
                total = total + (p.getPrixUnitaire() * listePlats.get(i).getQuantite());
            }
        }
        return total;
    }

    public Plat getPlatLePlusCher() {
        if (listePlats.isEmpty()) return null;

        Plat plusCher = listePlats.get(0).getPlat();
        for (int i = 1; i < listePlats.size(); i++) {
            Plat actuel = listePlats.get(i).getPlat();
            if (actuel.getPrixUnitaire() > plusCher.getPrixUnitaire()) {
                plusCher = actuel;
            }
        }
        return plusCher;
    }
}