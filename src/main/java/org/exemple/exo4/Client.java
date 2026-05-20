package org.exemple.exo4;

public class Client {
    private int id;
    private String nom;
    private String prenom;
    private String contactTelephonique;

    public Client(int id, String nom, String prenom, String contactTelephonique) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.contactTelephonique = contactTelephonique;
    }

    public int getId() { return id; }
    public String getNom() { return nom; }
    public String getPrenom() { return prenom; }
    public String getContactTelephonique() { return contactTelephonique; }
}