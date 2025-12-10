package com.walidzaaneun;

public class Produit {
    private long id;
    private String nom;
    private String description;
    private double prix;
    private int nbrStock;

    public Produit() {}

    public Produit(long id, String nom, String description, double prix, int nbrStock) {
        this.id = id;
        this.nom = nom;
        this.description = description;
        this.prix = prix;
        this.nbrStock = nbrStock;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getPrix() {
        return prix;
    }

    public void setPrix(double prix) {
        this.prix = prix;
    }

    public int getNbrStock() {
        return nbrStock;
    }

    public void setNbrStock(int nbrStock) {
        this.nbrStock = nbrStock;
    }

    @Override
    public String toString() {
        return "Produit{" +
                "id=" + id +
                ", nom='" + nom + '\'' +
                ", description='" + description + '\'' +
                ", prix=" + prix +
                ", nbrStock=" + nbrStock +
                '}';
    }
}
