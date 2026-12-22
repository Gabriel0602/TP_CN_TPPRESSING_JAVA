package tppressing;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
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
public abstract class Prestation {

    private char categorie;
//Constructeur 1

    //Pas abstraite: Constructeur n'est jamais abstrait, commun à toutes les prestations via l'heritage
    public Prestation(char categorie) {
        this.categorie = categorie;
    }

    @Override

    //Pas abstraite: commun à toutes les prestations via l'heritage
    public String toString() {
        return "Catégorie: " + categorie;
    }

    //Pas abstraite: Aucune difference quelque soit la catégorie
    public int indiceCategorie() {
        return categorie - 'A'; //Soustraction de code Unicode de A à celui de catégorie : donnant soit 0,1 ou 2

//        switch (categorie) {
//            case 'A':
//            case 'a':
//                return 0;
//            case 'B':
//            case 'b':
//                return 1;
//            case 'C':
//            case 'c':
//                return 2;
//            default:
//                return -1;
//        }
    }

    //Pas abstraite: Tarif de base du lavage est la même pour toutes les prestations
    public double lavage(double[][] tabTarifs) {
        return tabTarifs[0][indiceCategorie()];
    }

    //Pas abstraite: Tarif de base du sechage est la même pour toutes les prestations
    public double sechage(double[][] tabTarifs) {
        return tabTarifs[1][indiceCategorie()];

    }

    //Pas abstraite: Tarif de base du detachage est la même pour toutes les prestations
    public double detachage(double[][] tabTarifs) {
        return tabTarifs[2][indiceCategorie()];
    }

    //Pas abstraite: Tarif de base du repassage est la même pour toutes les prestations
    public double repassage(double[][] tabTarifs) {
        return tabTarifs[3][indiceCategorie()];
    }

    //Abstraite: Le Tarif du nettoyage correspond au cout total et varie donc  en fonction du type de prestation
    public abstract double nettoyage(double[][] tabTarifs);

//pour fichier Depot
    //Pas abstraite: methode commune a toutes les prestations
    public String versFichier() {
        return "" + categorie;
    }
}
