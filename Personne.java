

import java.util.Scanner;


public class Personne {

    public static void afficherMenu() {
        System.out.println("1) Ajouter une personne");
        System.out.println("2) Lister les personnes");
        System.out.println("3) Afficher les personnes majeures");
        System.out.println("4) Quitter");

    }

//fonction user choice
    public static int userChoice(Scanner scanner) {
        while (!scanner.hasNextInt()) {
            System.out.println("Entrée invalide. Veuillez faire un choix entre 1 et 4.");
            scanner.next(); // Consomme l'entrée invalide
            afficherMenu();
        }
        int choice = scanner.nextInt();
        scanner.nextLine();
        return choice;
    }

public static void main(String[] args) {
    


        Scanner scanner = new Scanner(System.in);
        String[] noms = new String[100];
        String[] prenoms = new String[100];
        int[] ages = new int[100];
        int count = 0; // Compteur
        int choice = 0;
        while (choice != 4) {
            afficherMenu();
            choice = userChoice(scanner);


        switch (choice) {
            case 1: 
            if (count < 100) {
                System.out.print ("Entrez le prénom : ");
                String prenomX = scanner.nextLine();
                // validation du prenom : pas de int
                while (prenomX.trim().isEmpty()) {
                    System.out.println("Le prénom ne peut pas être vide. Veuillez entrer un prénom valide.");
                    System.out.print("Entrez le prénom : ");
                    prenomX = scanner.nextLine();
                    
                }
                System.out.print("Entrez le nom : ");
                String nom = scanner.nextLine();
                while (nom.trim().isEmpty()) {
                    System.out.println("Le nom ne peut pas être vide. Veuillez entrer un nom valide.");
                    System.out.print("Entrez le nom : ");
                    nom = scanner.nextLine();
                }
                System.out.print("Entrez l'âge : ");
                while (!scanner.hasNextInt()) {
                    System.out.println("L'âge doit être un nombre entier strictement supérieur à 0. Veuillez entrer un âge valide.");
                    System.out.print("Entrez l'âge : ");
                    scanner.next();
                }
                int ageX = scanner.nextInt();
                scanner.nextLine(); 
                ages[count] = ageX;
                prenoms[count] = prenomX;
                noms[count] = nom;
                count++;
            }
            break;
            case 2:
                // Lister les personnes
                System.out.println("Liste des personnes :");
                if (count == 0) {
                    System.out.println("Aucune personne enregistrée.");
                } else {
                    for (int i = 0; i < count; i++) {
                        System.out.println("- Prénom : " + prenoms[i] + ", Nom : " + noms[i] + ", Âge : " + ages[i]);
                    }
                }
                break;
                case 3:
                // Afficher les personnes majeures
                System.out.println("Personnes majeures :");
                boolean Majeur = false;
                for (int i = 0; i < count; i++) {
                    if (ages[i] >= 18) {
                        System.out.println("- Prénom : " + prenoms[i] + ", Nom : " + noms[i] + ", Âge : " + ages[i]);
                        Majeur = true;
                    }
                }
                if (!Majeur) {
                    System.out.println("Aucune personne majeure enregistrée.");
                }
                break;
            case 4:
                System.out.println("Au revoir !");
                break;
        }
        }

        }

}
