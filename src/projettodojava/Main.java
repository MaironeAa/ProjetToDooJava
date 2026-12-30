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
        ArrayList<String> taches = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        int choix = 0;

        while (choix != 4) {
            System.out.println("\n--- MENU TO-DO LIST ---");
            System.out.println("1. Ajouter une tâche");
            System.out.println("2. Afficher les tâches");
            System.out.println("3. Supprimer une tâche");
            System.out.println("4. Quitter");
            System.out.print("Votre choix : ");

            choix = scanner.nextInt();
            scanner.nextLine(); // Vide le retour à la ligne

            if (choix == 1) {
                System.out.print("Entrez le nom de la tâche : ");
                String nouvelleTache = scanner.nextLine();
                taches.add(nouvelleTache);
                System.out.println("Tâche ajoutée !");
            } else if (choix == 2) {
                System.out.println("\n--- MES TÂCHES ---");
                if (taches.isEmpty()) {
                    System.out.println("Aucune tâche pour le moment.");
                } else {
                    for (int i = 0; i < taches.size(); i++) {
                        System.out.println((i + 1) + ". " + taches.get(i));
                    }
                }
                if (taches.isEmpty()) {
                    System.out.println("Aucune tâche à supprimer.");
                } else {
                    System.out.print("Entrez le numéro de la tâche à supprimer : ");
                    int numero = scanner.nextInt();
                    scanner.nextLine();
                    if (numero >= 1 && numero <= taches.size()) {
                        String tacheSupprimee = taches.remove(numero - 1);
                        System.out.println("Tâche supprimée : " + tacheSupprimee);
                    } else {
                        System.out.println("Numéro invalide.");
                    }
                }
            } else if (choix == 4) {
                System.out.println("Au revoir !");
            } else {
                System.out.println("Choix invalide.");
            }
        }
        scanner.close();
    }
}
