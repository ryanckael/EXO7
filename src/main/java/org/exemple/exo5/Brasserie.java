package org.exemple.exo5;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Brasserie {
    private ArrayList<Boisson> catalogueBoissons = new ArrayList<>();
    private ArrayList<Client> listeClients = new ArrayList<>();
    private ArrayList<Commande> listeCommandes = new ArrayList<>();

    public void ajouterBoisson(Boisson b) { catalogueBoissons.add(b); }
    public void ajouterClient(Client c) { listeClients.add(c); }
    public void ajouterCommande(Commande cmd) { listeCommandes.add(cmd); }

    // Recherche de boissons par mot-clé (sans faire attention aux majuscules)
    public ArrayList<Boisson> rechercherBoissons(String motCle) {
        ArrayList<Boisson> resultat = new ArrayList<>();
        String recherche = motCle.toLowerCase();

        for (int i = 0; i < catalogueBoissons.size(); i++) {
            Boisson b = catalogueBoissons.get(i);
            if (b.getNom().toLowerCase().contains(recherche)) {
                resultat.add(b);
            }
        }
        return resultat;
    }

    // Recherche de clients par mot-clé (Nom, Prénom ou Email)
    public ArrayList<Client> rechercherClients(String motCle) {
        ArrayList<Client> resultat = new ArrayList<>();
        String recherche = motCle.toLowerCase();

        for (int i = 0; i < listeClients.size(); i++) {
            Client c = listeClients.get(i);
            if (c.getNom().toLowerCase().contains(recherche) ||
                    c.getPrenom().toLowerCase().contains(recherche) ||
                    c.getEmail().toLowerCase().contains(recherche)) {
                resultat.add(c);
            }
        }
        return resultat;
    }

    // Compte les clients selon leur numéro (Orange, Yas/Telma, Airtel)
    public Map<String, Integer> compterClientsParOperateur() {
        Map<String, Integer> map = new HashMap<>();
        map.put("Orange", 0);
        map.put("Yas", 0);
        map.put("Airtel", 0);

        for (int i = 0; i < listeClients.size(); i++) {
            String tel = listeClients.get(i).getContactTelephonique();

            if (tel.startsWith("034") || tel.startsWith("+26134")) {
                map.put("Orange", map.get("Orange") + 1);
            } else if (tel.startsWith("033") || tel.startsWith("+26133")) {
                map.put("Yas", map.get("Yas") + 1);
            } else if (tel.startsWith("032") || tel.startsWith("+26132")) {
                map.put("Airtel", map.get("Airtel") + 1);
            }
        }
        return map;
    }
}