package com.walidzaaneun;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        IMetier<Produit> metierProduit= new MetierProduitImpl();
        int choix;
        Scanner sc = new Scanner(System.in);

        while(true){
            System.out.println("===== MENU =====");
            System.out.println("1 : Afficher la liste des produits");
            System.out.println("2 : Rechercher un produit par son id");
            System.out.println("3 : Ajouter un nouveau produit");
            System.out.println("4 : Supprimer un produit par id");
            System.out.println("5 : Quitter");
            System.out.print("Choisissez une option : ");

            choix = sc.nextInt();
            switch(choix){
                case 1:
                    metierProduit.getAll().forEach(System.out::println);
                    break;
                case 2:
                    System.out.print("Entrer l'id de produit : ");
                    metierProduit.findById(sc.nextInt());
                    break;
                case 3:
                    System.out.print("Entrer l'id de produit : ");
                    long id = sc.nextLong();
                    System.out.print("Entrer le nom de produit : ");
                    String nom = sc.next();
                    System.out.print("Entrer le prix de produit : ");
                    double prix = sc.nextDouble();
                    System.out.print("Entrer la description de produit : ");
                    String desc = sc.next();
                    System.out.print("Entrer le nombre de stock de produit : ");
                    int nbrStck = sc.nextInt();
                    metierProduit.add(new Produit(id, nom, desc, prix, nbrStck));
                    System.out.println("produit ajouté");
                    break;
                case 4:
                    System.out.print("Entrer l'id de produit : ");
                    metierProduit.delete(sc.nextLong());
                    System.out.println("produit supprimé");
                    break;
                case 5:
                    System.out.println("Programme terminé");
                    sc.close();
                    System.exit(0);
                default:
                    System.out.println("Option invalide, veuillez réessayer");

            }

        }

    }
}