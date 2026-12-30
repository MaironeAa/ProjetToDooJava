/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package projettodojava;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author maironeangelina
 */

public class Main {
    public static void main(String[] args) {
        // Liste pour stocker les tâches de l'utilisateur
        ArrayList<String> taches = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        int choix = 0;

        System.out.println("=== BIENVENUE DANS VOTRE GESTIONNAIRE DE TÂCHES ===");

        while (choix != 4) {
            System.out.println("\n--- MENU TO-DO LIST ---");
            System.out.println("1. Ajouter une tâche");
            System.out.println("2. Afficher les tâches");
            System.out.println("3. Supprimer une tâche");
            System.out.println("4. Quitter");
            System.out.print("Votre choix : ");

            // Vérification que l'utilisateur saisit bien un nombre
            if (!scanner.hasNextInt()) {
                System.out.println("Erreur : veuillez entrer un chiffre entre 1 et 4.");
                scanner.nextLine();
                continue;
            }

            choix = scanner.nextInt();
            scanner.nextLine();

            if (choix == 1) {
                System.out.print("Entrez le nom de la tâche : ");
                String nouvelleTache = scanner.nextLine();
                if (!nouvelleTache.trim().isEmpty()) {
                    taches.add(nouvelleTache);
                    System.out.println("Tâche ajoutée !");
                } else {
                    System.out.println("Erreur : la tâche ne peut pas être vide.");
                }
            } else if (choix == 2) {
                System.out.println("\n--- MES TÂCHES ---");
                if (taches.isEmpty()) {
                    System.out.println("Aucune tâche pour le moment.");
                } else {
                    for (int i = 0; i < taches.size(); i++) {
                        System.out.println((i + 1) + ". " + taches.get(i));
                    }
                }
            } else if (choix == 3) {
                if (taches.isEmpty()) {
                    System.out.println("Aucune tâche à supprimer.");
                } else {
                    System.out.print("Entrez le numéro de la tâche à supprimer : ");
                    if (scanner.hasNextInt()) {
                        int numero = scanner.nextInt();
                        scanner.nextLine();
                        if (numero >= 1 && numero <= taches.size()) {
                            String tacheSupprimee = taches.remove(numero - 1);
                            System.out.println("Tâche supprimée : " + tacheSupprimee);
                        } else {
                            System.out.println("Numéro invalide.");
                        }
                    } else {
                        System.out.println("Erreur : veuillez entrer un numéro valide.");
                        scanner.nextLine();
                    }
                }
            } else if (choix == 4) {
                System.out.println("Au revoir !");
            } else {
                System.out.println("Choix invalide. Veuillez choisir entre 1 et 4.");
            }
        }
        scanner.close();
    }
}
