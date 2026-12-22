/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tppressing;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.LocalDate;
import java.util.Scanner;

/**
 *
 * @author gabriel
 */
/* 
DELVAUX-LUNN Gabriel
LEBAS Louis
GRP BB
17/11/26
 */
public class TPPressing {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws IOException {

//double[][] tabTarifs = {{8,12,14},{4,4.20,4.40},{3,4.50,5.25},{5,5,8}};
        // Etablissement monEtab = new Etablissement("nom",tabTarifs);
        //monEtab.depuisFichierClients();
        //monEtab.afficher();
        //monEtab.ajouter("toto", "0283920203820");
        //monEtab.ajouter("titi", "48329338393","tit@gmail.com");
        //monEtab.versFichierClients();
        //monEtab.depuisFichierClients();
        //monEtab.afficher();
        //2-Question5
        Scanner sc = new Scanner(System.in);
        double[][] tabTarifs = {{8, 12, 14}, {4, 4.20, 4.40}, {3, 4.50, 5.25}, {5, 5, 8}};
        Etablissement monEtab = new Etablissement("Pressing", tabTarifs);
        
        try { //Au cas ou les fichiers seraient vides ou pas (Gemini)
    monEtab.depuisFichierClients();
    monEtab.depuisFichierDepots();
      } catch (FileNotFoundException e) { // Si les fichiers n'existent pas encore, on démarre simplement à vide
      }

        int choix = 0;

        while (choix != 5) {
            System.out.println(monEtab.getNom());
            System.out.println("MENU PRESSING");
            monEtab.afficher();
            System.out.println("1: Déposer des Vêtements");
            System.out.println("2: Retirer des vêtements");
            System.out.println("3: Lister les depots d'une date");
            System.out.println("4: Lister les depots efféctués entre deux dates");
            System.out.println("5: Quitter");
            System.out.println("Que voulez vous faire: ");

            choix = sc.nextInt();
            sc.nextLine();

            switch (choix) {
                case 1:
                    monEtab.deposer();
                    break;

                case 2:
                    monEtab.retirer();
                    break;

                case 3:
                    System.out.println("Entrez une date (AAAA-MM-JJ)");
                    LocalDate dateD = LocalDate.parse(sc.nextLine());
                    monEtab.lister(dateD);
                    break;

                case 4:
                    System.out.println("Votre nom :");
                    String nom = sc.nextLine();
                    System.out.println("Votre numéro de téléphone:");
                    String tel = sc.nextLine();
                    System.out.println("Date de début (AAAA-MM-JJ): ");
                    LocalDate dateDeb = LocalDate.parse(sc.nextLine());
                    System.out.println("Date de fin (AAAA-MM-JJ): ");
                    LocalDate datefin = LocalDate.parse(sc.nextLine());
                    monEtab.lister(nom, tel, dateDeb, datefin);
                    break;

                case 5:
                    System.out.println("Merci, à bientot!");
                    break;

                default:
                    System.out.print("ERREUR: Veuillez rechoisir");

            }

        }
        monEtab.versFichierClients();
        monEtab.versFichierDepots();

    }
    
}
