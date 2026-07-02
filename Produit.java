// /*
// 1) Lister tous les produits
// 2) Ajouter un produit
// 3) Afficher les prix par ordre croissant
// 4) Rechercher un produit par son code
// 5) Quitter
// */

import java.util.ArrayList;
import java.util.Scanner;
public class Produit {

    Scanner scanner = new Scanner(System.in);
    //nos ffonctions

    // fonction menu
    public static void afficherMenu() {
        
        System.out.println("1) Lister tous les produits");
        System.out.println("2) Ajouter un produit");
        System.out.println("3) Afficher les prix par ordre croissant");
        System.out.println("4) Rechercher un produit par son code");
        System.out.println("5) Quitter");
        System.out.println("Bienvenue ! entrez votre choix : ");

         
        }

    //fonction user choice
    public static int userChoice(Scanner scanner) {
        while (!scanner.hasNextInt()) {
            System.out.println("Entrée invalide. Veuillez entrer un nombre entre 1 et 6.");
            scanner.next(); // Consomme l'entrée invalide
            afficherMenu();
        }
        int choice = scanner.nextInt();
        scanner.nextLine(); // Consomme le saut de ligne après l'entier
        return choice;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> produits = new ArrayList<>();
        ArrayList<Double> prix = new ArrayList<>();
        ArrayList<String> descriptions = new ArrayList<>();
        ArrayList<String> codes = new ArrayList<>();
        ArrayList<Integer> quantites = new ArrayList<>();
        int choice = 0;
        while (choice != 5) {
            afficherMenu();
            choice = userChoice(scanner);

        switch (choice) {
            case 1:
                // Logique pour lister les produits
                System.out.println("Liste des produits :");
//                System.out.println(produits);
               if (produits.isEmpty()) {
                    System.out.println("Aucun produit disponible.");
                } else {
                    for (int i = 0; i < produits.size(); i++) {
                        // Afficher nom du produit sous format non brut
                        System.out.println("- Nom : " + produits.get(i));
                        System.out.println("  Prix : " + prix.get(i));
                        System.out.println("  Description : " + descriptions.get(i));
                        System.out.println("  Code : " + codes.get(i));
                        System.out.println("  Quantité en stock : " + quantites.get(i));
                        // quantite en stock = nombre de produits dans le tableau
                    }
                }
                break;
            case 2:
                // ajouter un produit
                System.out.println("Ajout d'un produit :");
                System.out.print("Nom du produit : ");
                String nomX = scanner.nextLine();
                while (nomX.trim().isEmpty()) {
                    System.out.println("Le nom du produit ne peut pas être vide. Veuillez entrer un nom valide.");
                    System.out.print("Nom du produit : ");
                    nomX = scanner.nextLine();
                }
                double prixX = 0; // variable "vide"
                boolean prixValide = false;

                while (!prixValide) {
                    System.out.print("Prix du produit : ");
                    if (!scanner.hasNextDouble()) {
                        System.out.println("Entrée invalide. Veuillez entrer un nombre valide.");
                        scanner.next(); 
                        continue; 
                    }
                    prixX = scanner.nextDouble();
                    scanner.nextLine(); 
                    if (prixX <= 0) {
                        System.out.println("Le prix doit être un nombre strictement supérieur à 0.");
                    } else {
                        prixValide = true; 
                    }
                }
                // quantité en stock du produit 
                int quantiteX = 0;
                boolean quantiteValide = false;
                while (!quantiteValide) {
                    System.out.print("Quantité en stock du produit : ");
                    if (!scanner.hasNextInt()) {
                        System.out.println("Entrée invalide. Veuillez entrer un nombre entier.");
                        scanner.next();
                        continue; 
                    }
                    quantiteX = scanner.nextInt();
                    scanner.nextLine(); 
                    if (quantiteX < 0) {
                        System.out.println("La quantité doit être un nombre entier positif ou nul.");
                    } else {
                        quantiteValide = true;
                    }
                }
                //desciption produit
                System.out.print("Description du produit : ");
                String descriptionX = scanner.nextLine();
                // Génération d'un code unique pour le produit type PR0001
                String codeX = "PR" + String.format("%04d", produits.size() + 1);
                // Ajouter produit à la liste
                produits.add(nomX);
                prix.add(prixX);
                quantites.add(quantiteX);
                descriptions.add(descriptionX);
                codes.add(codeX);
                System.out.println("Produit ajouté avec succès !");
                break;
            case 3:
            System.out.println("Prix par ordre croissant :");
            ArrayList<Integer> indices = new ArrayList<>();
            for (int i = 0; i < prix.size(); i++) indices.add(i);

            indices.sort((a, b) -> Double.compare(prix.get(a), prix.get(b)));

            for (int i : indices) {
                System.out.println("- " + produits.get(i) + " : " + prix.get(i));
            }
            break;
            case 4:
                System.out.println("Recherche d'un produit par son code :");
                System.out.print("Entrez le code du produit : ");
                String codeRecherche = scanner.nextLine();
                // Rechercher le produit par son code (à implémenter)
                boolean trouve = false;
                for (int i = 0; i < codes.size(); i++) {
                    if (codes.get(i).equals(codeRecherche)) {
                        System.out.println("Produit trouvé :");
                        System.out.println("- Nom : " + produits.get(i));
                        System.out.println("- Prix : " + prix.get(i));
                        System.out.println("- Description : " + descriptions.get(i));
                        trouve = true;
                        break;
                    }
                }
                if (!trouve) {
                    System.out.println("Produit non trouvé.");
                }
                break;
            case 5:
                // quitter
                System.out.println("Au revoir !");
                break;
            default:
                System.out.println("Choix invalide. Veuillez entrer un nombre entre 1 et 6.");
        }
    }
    scanner.close();
    }
}