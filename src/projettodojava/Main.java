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

            if (choix == 4) {
                System.out.println("Au revoir !");
            } else {
                System.out.println("Fonctionnalité en cours de développement...");
            }
        }
        scanner.close();
    }
}
