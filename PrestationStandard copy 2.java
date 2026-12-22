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
public class PrestationStandard extends Prestation {

    public PrestationStandard(char categorie) {
        super(categorie);
    }

    @Override
    public String toString() {
        return super.toString();
    }

//2-Question4
    @Override
    public double nettoyage(double[][] tabTarifs) {
        return lavage(tabTarifs) + sechage(tabTarifs) + detachage(tabTarifs) + repassage(tabTarifs);
    }

}
