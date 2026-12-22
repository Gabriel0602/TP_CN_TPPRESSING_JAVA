/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tppressing;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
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
public class Etablissement {

    String nom;
    int nbreClients;
    int nbreDepots;
    Client[] tabClients;
    Depot[] tabDepots;
    double[][] tabTarifs = {{8, 12, 14}, {4, 4.20, 4.40}, {3, 4.50, 5.25}, {5, 5, 8}};
    static final int MAX_CLIENTS = 10;
    static final int MAX_DEPOTS = 10;
    private static final String FICH_CLIENTS = "FichierClients.txt";
    private static final String FICH_DEPOTS = "FichierDEPOTS.txt";

    public Etablissement(String nom, double[][] tabTarifs) {
        this.nom = nom;
        this.tabTarifs = tabTarifs;
        this.tabClients = new Client[MAX_CLIENTS];
        this.tabDepots = new Depot[MAX_DEPOTS];

    }
//Affichage de la grille des prix et l'entreprise

    public void afficher() {

        System.out.println("Tarifs (en euros): ");
        System.out.println("                A       B       C         ");

        String[] type = {"Lavage :   ", "Sechage :  ", "Detachage :", "Repassage :"};
        for (int i = 0; i < tabTarifs.length; i++) {
            System.out.printf("%-9s", type[i]); //formatage permettant de créer un alignement d'espace égal

            for (int j = 0; j < tabTarifs[i].length; j++) {
                System.out.printf("%8.2f", tabTarifs[i][j]);

            }
            System.out.println();
        }
//Affichage du nombre de Clients
        System.out.println("Nombre de clients : " + nbreClients);
        System.out.println("Clients :");
        for (int i = 0; i < nbreClients; i++) {
            System.out.println(" " + tabClients[i]);//Affichage des clients
//affichage du nombre de Depots
        }
        System.out.println("Nombre de Depots : " + nbreDepots);
        System.out.println("Depots :");
        for (int i = 0; i < nbreDepots; i++) { //Affichage des depots
            System.out.println(" " + tabDepots[i]);
        }
    }
//Methode pour ajouter un client

    public Client ajouter(String nom, String tel) {
        Client newClients = new Client(nom, tel);
        if (this.nbreClients < MAX_CLIENTS) {
            int i = nbreClients - 1; //Lecture du tableau depuis la fin (Même chose que dans le TD Siège)
            while (i >= 0 && tabClients[i].placerApres(newClients)) {
                tabClients[i + 1] = tabClients[i];
                i--;
            }
            tabClients[i + 1] = newClients;
            nbreClients++;
            return newClients;
        }
        return null;
    }
//IDEM

    public Client ajouter(String nom, String tel, String email) {
        Client newClients = new Client(nom, tel, email);
        if (this.nbreClients < MAX_CLIENTS) {
            int i = nbreClients - 1;
            while (i >= 0 && tabClients[i].placerApres(newClients)) {
                tabClients[i + 1] = tabClients[i];
                i--;
            }
            tabClients[i + 1] = newClients;
            nbreClients++;
            return newClients;
        }
        return null;
    }
// Methiode de Recherche de CLients dans le tableau 

    public Client rechercher(String nom, String tel) {
        Client newClients = new Client(nom, tel);
        for (int i = 0; i < nbreClients; i++) {
            //Utilisation des getters et de methode equals() pour comparer les noms et les numeros de tel
            if (tabClients[i].getNom().equals(newClients.getNom()) && tabClients[i].getTel().equals(newClients.getTel())) {
                return tabClients[i];
            }

        }
        return null;
    }

    // 1-Question 7
    //Ajouter pour Prestation Express
    public double ajouter(Client client, char categorie, boolean repassage) {
        PresationExpress prestation = new PresationExpress(categorie, repassage);
        double prixPrest = prestation.nettoyage(this.tabTarifs);
        if (this.nbreDepots < MAX_DEPOTS) {
            int numero = this.nbreDepots + 1;//
            LocalDateTime dateD = LocalDateTime.now();

            this.tabDepots[this.nbreDepots] = new Depot(numero, client, prestation, prixPrest, dateD);
            this.nbreDepots++;

        }
        return prixPrest;

    }
    //ajouter pour Prestation Standard

    public double ajouter(Client client, char categorie) {
        PrestationStandard prestation = new PrestationStandard(categorie);
        double prixPrest = prestation.nettoyage(this.tabTarifs);
        if (this.nbreDepots < MAX_DEPOTS) {
            int numero = this.nbreDepots + 1;
            LocalDateTime dateD = LocalDateTime.now();

            this.tabDepots[this.nbreDepots] = new Depot(numero, client, prestation, prixPrest, dateD);
            this.nbreDepots++;

        }
        return prixPrest;
    }
    //ajouter pour prestantion Intensive 

    public double ajouter(Client client, char categorie, int typeTache) {
        PrestationIntensive prestation = new PrestationIntensive(categorie, typeTache);
        double prixPrest = prestation.nettoyage(this.tabTarifs);
        if (this.nbreDepots < MAX_DEPOTS) {
            int numero = this.nbreDepots + 1;
            LocalDateTime dateD = LocalDateTime.now();

            this.tabDepots[this.nbreDepots] = new Depot(numero, client, prestation, prixPrest, dateD);
            this.nbreDepots++;

        }
        return prixPrest;
    }

//-------------------------------------------------------------------------------------
    //PARTIE2
//-------------------------------------------------------------------------------------
    //2-Question1
    public void deposer() {

        Scanner sc = new Scanner(System.in);

        System.out.println("Donnez votre nom"); //demander le nom et le numéro de téléphone du client 
        String nom = sc.nextLine();
        System.out.println("Donnez votre numéro");
        String tel = sc.nextLine();

        Client client = rechercher(nom, tel); //on recheche si il y a un client déjà existant

        if (client == null && nbreClients < MAX_CLIENTS) { //Si il ny pas de clients correspondants et que le tableau est plein
            client = ajouter(nom, tel);
        } else if (client == null) {
            System.out.println("Le tableau est plein, impossible d'ajouter un nouveau client, revenez à un autre moment");
        }

        //Si le client existe deja, il passe à la suite
        System.out.println("Est ce que vous voulez déposer un vetement ?");
        String continuer = sc.nextLine();

        while (continuer.equals("oui")) { //Condition pour savoir si le client deposer des vetement

            System.out.println("Quel type de vetement voulez vous déposer ? A : vetement leger, B : vetement moyen, C : vetement lourd ou structure");
            char categorie = sc.nextLine().toUpperCase().charAt(0); //prends la prochaine lettre, majuscule ou minuscule correspondant au type de depot

            System.out.println("Quel est le type de prestation choisit ? 1 : Standard, 2 : Express, 3 : Intensive");
            int type = sc.nextInt();// Type de prestation
            sc.nextLine();

            double prix = 0; //Le prix commence à 0

            if (type == 1) {  //Prestation Standard

                prix = ajouter(client, categorie); // on utilise la methode ajouter qui renvoie le prix 

            } else if (type == 2) {  //Prestation Express

                System.out.println("Avec repassage ?"); //Choix du repassage
                String choix = sc.nextLine();

                //Transformer (oui/non) en boolean
                if (choix.equals("oui")) {

                    boolean repassage = true;
                    prix = ajouter(client, categorie, repassage); // on revoie le prix s'il y a un repassage

                } else {

                    boolean repassage = false;
                    prix = ajouter(client, categorie, repassage); // on renvoie le prix s'il n'y a pas de repassage

                }

            } else if (type == 3) { //Prestation Intensive

                System.out.println("Quel est le type de tâche ? 1 : sueur, 2 : vin, 3 : graisse, 4 : encre"); //Choix de la tache 
                int typeTache = sc.nextInt();
                sc.nextLine();
                prix = ajouter(client, categorie, typeTache); // on renvoie le prix en fonction du type de tache 

            } else {

                System.out.println("Choix invalide");

            }

            System.out.println("Prix de la prestation : " + prix);

            System.out.println("Voulez vous continuer de déposer un vetement ? (oui ou non)");
            continuer = sc.nextLine();
        }
    }

    public void retirer() {

        Scanner sc = new Scanner(System.in);
        System.out.println("Donnez votre nom"); //demander le nom et le numéro de téléphone du client 
        String nom = sc.nextLine();
        System.out.println("Donnez votre numéro");
        String tel = sc.nextLine();

        Client client = rechercher(nom, tel); //on recheche si il y a un client déjà existant

        if (client == null) { //Si il ny pas de clients correspondants 

            deposer(); //Renvoie le client vers la page de dépot

        } else {

            boolean recherche = false; // false si le depot n'a pas encore été retiré

            for (int i = 0; i < nbreDepots; i++) {
                if (tabDepots[i].getClient() == client && tabDepots[i].getDateR() == null) {
                    System.out.println(tabDepots[i]);

                    tabDepots[i].retirer();
                    recherche = true;

                }
            }

            if (recherche == false) {
                System.out.println("Depot non trouvé..."); // Si tout les depots sont recuperés
            }

        }

    }

    //2-Question2
    public void lister(LocalDate dateD) {

        boolean verif = false;
        System.out.println("Voici les depots datant du: " + dateD);
        for (int i = 0; i < nbreDepots; i++) {
            if (tabDepots[i].getDateD().toLocalDate().equals(dateD)) { //On cherche le LocalDateTime du depot, .toLocalDate permet de seulement garder la date et non pas l'heure
                System.out.println(tabDepots[i]);
                verif = true;
            }

        }
        if (verif == false) {
            System.out.println("Aucun depot à cette date");

        }

    }

    public void lister(String nom, String tel, LocalDate dateDeb, LocalDate dateFin) {

        boolean verif = false;
        System.out.println("Le depot de " + nom + " entre les dates du " + dateDeb + " et du" + dateFin + " : ");
        for (int i = 0; i < nbreDepots; i++) {
            if (tabDepots[i].getClient().getNom().equals(nom) && tabDepots[i].getClient().getTel().equals(tel) && tabDepots[i].getDateD().toLocalDate().isAfter(dateDeb) && tabDepots[i].getDateD().toLocalDate().isBefore(dateFin)) {
                System.out.println(tabDepots[i]);
                verif = true;
            }
        }
        if (verif == false) {
            System.out.println("Aucun depot entre ces dates");
        }
    }

    // 2-Question 3
    public void versFichierClients() throws IOException {
        FileWriter fich = new FileWriter(FICH_CLIENTS);
        //ouvertur du fichier texte en mode écriture
        for (int i = 0; i < nbreClients; i++) {
            Client c = tabClients[i];
            String ligne = c.versFichier();
            fich.write(ligne + System.lineSeparator()); //Passage à la ligne (lineSeparator)    
        }
        fich.close(); //fermeture du fichier 
    }

    public void depuisFichierClients() throws FileNotFoundException, IOException {
        FileReader fich = new FileReader(FICH_CLIENTS);
        //Ouverture du fichier en mode lecture
        BufferedReader br = new BufferedReader(fich);
        nbreClients = 0;
        String ligne = br.readLine();//lie une ligne
        while (ligne != null) { //Tant qu'on n'est pas a la fin du fichier 
            Client c;
            String tab[] = ligne.split(" : ");
            if (tab.length == 2) {
                c = new Client(tab[0], tab[1]);
            } else {
                c = new Client(tab[0], tab[1], tab[2]);
            }
            tabClients[nbreClients] = c;
            nbreClients++;
            ligne = br.readLine();
        }
        fich.close(); // fermeture du fichier
    }

    public void versFichierDepots() throws IOException {
        FileWriter fich = new FileWriter(FICH_DEPOTS);
        //ouvertur du fichier texte en mode écriture
        for (int i = 0; i < nbreDepots; i++) {
            Depot d = tabDepots[i];
            String ligne = d.versFichier();
            fich.write(ligne + System.lineSeparator()); //Passage à la ligne (lineSeparator)    
        }
        fich.close(); //fermeture du fichier 
    }

    public void depuisFichierDepots() throws FileNotFoundException, IOException {
        FileReader fich = new FileReader(FICH_DEPOTS);
        //Ouverture du fichier en mode lecture
        BufferedReader br = new BufferedReader(fich);
        nbreDepots = 0;

        String ligne = br.readLine();//lie une ligne

        while (ligne != null) { //Tant qu'on n'est pas a la fin du fichier

            //1ere ligne
            String tab[] = ligne.split(" : ");
            int num = Integer.parseInt(tab[0]);
            LocalDateTime depot = LocalDateTime.parse(tab[1]);
            LocalDateTime retrait = null;
            if (tab.length == 3) {
                retrait = LocalDateTime.parse(tab[1]);
            }

            // Ligne 2
            Client c;
            String ligne2 = br.readLine();
            tab = ligne2.split(" : "); //permet de séparer en 2 cases
            c = rechercher(tab[0], tab[1]);

            //ligne 3
            Prestation p;
            String ligne3 = br.readLine();
            tab = ligne3.split(" : "); //permet de séparer en 2 cases
            char categorie = tab[0].charAt(0); //permet de retransformer le A (String) en char. 
            double prix;

            if (tab.length == 2) { //Cas d'une prestation Standard 
                p = new PrestationStandard(categorie);
                prix = Double.parseDouble(tab[1]);
            } else if (tab[1].equals("true") || tab[1].equals("false")) { // condition d'une prestation Express
                p = new PresationExpress(categorie, Boolean.parseBoolean(tab[1]));
                prix = Double.parseDouble(tab[2]);
            } else { //Sinon c'est une prestation Intensive
                p = new PrestationIntensive(categorie, Integer.parseInt(tab[1]));
                prix = Double.parseDouble(tab[2]);
            }

            // Creation du depot en fonction du fichier
            Depot d = new Depot(num, c, p, prix, depot);
            if (retrait != null) { // Verifie si ca à deja été retiré
                d.retirer();
            }

            tabDepots[nbreDepots] = d;
            nbreDepots++;
            ligne = br.readLine();

        }
        fich.close(); // fermeture du fichier
    }

    public String getNom() {
        return this.nom;
    }

}
