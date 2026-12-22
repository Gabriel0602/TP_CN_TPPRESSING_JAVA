/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tppressing;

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
public class Client {

    private String nom;
    private String tel;
    private String email;
//Constructeur

    public Client(String nom, String tel) {
        this.nom = nom;
        this.tel = tel;
    }
//2eme constructeur

    public Client(String nom, String tel, String email) {
        this.nom = nom;
        this.tel = tel;
        this.email = email;
    }

    @Override
    public String toString() {
        return "Nom : " + nom + ", "
                + "N°tel : " + tel;
    }

    public boolean placerApres(Client autre) {
//appel de la methode compareTo() qui compare l'ordre lexicograpgique en renvoyant un nombre positif,negatif ou 0 si lexicographiquement équivalent
        if (this.nom.compareTo(autre.nom) > 0) {
            return true;
        } else if (this.nom.compareTo(autre.nom) < 0) {
            return false;
        } else {
            if (this.tel.compareTo(autre.tel) > 0) {
                return true;
            } else {
                return false;
            }
        }

    }
//Getter

    public String getNom() {
        return nom;
    }
//Getter

    public String getTel() {
        return tel;
    }
//Vers fichier pour l'écriture du fichier Client

    public String versFichier() {
        if (email == null) {
            return nom + " : " + tel;
        } else {
            return nom + " : " + tel + " : " + email;
        }
    }
//Vers fichier pour le fichier Dépot

    public String versFichier2() {
        return nom + " : " + tel;
    }
}
