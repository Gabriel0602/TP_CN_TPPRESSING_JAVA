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
public class PresationExpress extends Prestation {

    private boolean repassage;

    public PresationExpress(char categorie, boolean repassage) {
        super(categorie);
        this.repassage = repassage;
    }

    @Override
    public String toString() {
        return "Prestation Express" + repassage;
    }

    // Prix different en fonction de la prestation
    @Override
    public double nettoyage(double[][] tabTarifs) {
        double prix = lavage(tabTarifs) + sechage(tabTarifs);
        if (this.repassage) {
            prix += repassage(tabTarifs);
        }
        return prix;
    }
    //pour fichier Depot

    @Override
    public String versFichier() {
        return super.versFichier() + " : " + repassage;
    }

}
