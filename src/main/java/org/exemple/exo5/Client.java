package org.exemple.exo5;

public class Client {
    private int id;
    private String nom;
    private String prenom;
    private String contactTelephonique;
    private String email; // Optionnel

    // Constructeur complet avec email
    public Client(int id, String nom, String prenom, String contactTelephonique, String email) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.contactTelephonique = contactTelephonique;
        this.email = email;
    }

    // Constructeur sans email (si le client n'en donne pas)
    public Client(int id, String nom, String prenom, String contactTelephonique) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.contactTelephonique = contactTelephonique;
        this.email = ""; // Chaîne vide par défaut
    }

    public int getId() { return id; }
    public String getNom() { return nom; }
    public String getPrenom() { return prenom; }
    public String getContactTelephonique() { return contactTelephonique; }
    public String getEmail() { return email; }
}