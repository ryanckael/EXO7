package org.exemple.exo3;

public class Auteur {
    private int id;
    private String prenom;
    private String nomFamille;
    private String nomAuteur;
    private String dateNaissance;
    private String genre;
    private String pays;

    public Auteur(int id, String prenom, String nomFamille, String nomAuteur, String dateNaissance, String genre, String pays) {
        this.id = id;
        this.prenom = prenom;
        this.nomFamille = nomFamille;
        this.nomAuteur = nomAuteur;
        this.dateNaissance = dateNaissance;
        this.genre = genre;
        this.pays = pays;
    }

    public int getId() { return id; }
    public String getPrenom() { return prenom; }
    public String getNomFamille() { return nomFamille; }
    public String getNomAuteur() { return nomAuteur; }
    public String getDateNaissance() { return dateNaissance; }
    public String getGenre() { return genre; }
    public String getPays() { return pays; }
}