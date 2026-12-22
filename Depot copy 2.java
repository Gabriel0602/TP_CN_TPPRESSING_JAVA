/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tppressing;

import java.time.LocalDateTime;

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
public class Depot {

    private int num;
    private Client client;
    private Prestation prest;
    private double prix;
    private LocalDateTime dateD;
    private LocalDateTime dateR;
    Client getClient;

    public Depot(int num, Client client, Prestation prest, double prix, LocalDateTime dateD) {
        this.num = num;
        this.client = client;
        this.prest = prest;
        this.prix = prix;
        this.dateD = dateD;
    }

    @Override
    public String toString() {
        return "Numero : " + num + ", client : " + client + ", prestation : " + prest + ", prix : " + prix + ", date depot : " + dateD + ", date recuperation : " + dateR;
    }
    //2-Question1

    public void retirer() { //Permet de donner une valeur a dateR dans retirer de Depot
        this.dateR = LocalDateTime.now();

    }

    public Client getClient() {
        return client;
    }

    public LocalDateTime getDateR() {
        return dateR;
    }

    //2-Question2
    public LocalDateTime getDateD() {
        return dateD;
    }

//pour fichier Depot
    public String versFichier() {
        if (dateR != null) {
            return num + " : " + dateD + " : " + dateR + "\n" + client.versFichier2() + "\n" + prest.versFichier() + " : " + prix; // a la place de \n on aurait pû utiliser System.linSeparator()
        } else {
            return num + " : " + dateD + " : " + System.lineSeparator() + client.versFichier2() + System.lineSeparator() + prest.versFichier() + " : " + prix;

        }

    }

}
