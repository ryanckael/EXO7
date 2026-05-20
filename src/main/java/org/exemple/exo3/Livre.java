package org.exemple.exo3;

public class Livre {
    private int id;
    private String titre;
    private int nombrePages;
    private String dateParution;
    private String resume;
    private GenreLivre genre;
    private Auteur auteur;

    public Livre(int id, String titre, int nombrePages, String dateParution, String resume, GenreLivre genre, Auteur auteur) {
        this.id = id;
        this.titre = titre;
        this.nombrePages = nombrePages;
        this.dateParution = dateParution;
        this.resume = resume;
        this.genre = genre;
        this.auteur = auteur;
    }

    public int getId() { return id; }
    public String getTitre() { return titre; }
    public int getNombrePages() { return nombrePages; }
    public String getDateParution() { return dateParution; }
    public String getResume() { return resume; }
    public GenreLivre getGenre() { return genre; }
    public Auteur getAuteur() { return auteur; }
}