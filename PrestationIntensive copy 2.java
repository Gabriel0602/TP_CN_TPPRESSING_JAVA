/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tppressing;

/**
 *
 * @author ·gabriel
 */
/* 
DELVAUX-LUNN Gabriel
LEBAS Louis
GRP BB
17/11/26
 */
public class PrestationIntensive extends PrestationStandard {

    private int typeTache;
    private static final double[] MAJORATIONS = {0.10, 0.20, 0.30, 0.40};

    public PrestationIntensive(char categorie, int typeTache) {
        super(categorie);
        this.typeTache = typeTache;
    }

    @Override
    public String toString() {
        return super.toString() + "Type de Tache: " + typeTache;
    }

    @Override
    public double lavage(double[][] tabTarifs) {
        return super.lavage(tabTarifs) * (1 + MAJORATIONS[this.typeTache - 1]);
    }

    @Override
    public double detachage(double[][] tabTarifs) {
        return super.detachage(tabTarifs) * (1 + MAJORATIONS[this.typeTache - 1]);
    }

    @Override
    public String versFichier() {
        return super.versFichier() + " : " + typeTache;
    }
}
