/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.eserciziomonete;

/**
 *
 * @author marco
 */
public class Eserciziomonete {
    private static final int COSTO_POZIONE = 6;
    public static void main(String[] args) {
        Portamonete p = new Portamonete();
        System.out.println("Monete iniziali: " + p.getMonete());
        p.raccogli(5);
        System.out.println( "Monete dopo la prima stanza: " + p.getMonete());
        p.raccogli(3);
        System.out.println("Monete dopo la seconda stanza: " + p.getMonete());
    
    
        //boolean primoacquisto = p.spendi(COSTO_POZIONE);
        p.raccogli(5, 3, 2);
        System.out.println("monete: " + p.getMonete());
        System.out.println("primo acquisto: " + p.spendi(COSTO_POZIONE));
        System.out.println("monete: " + p.getMonete());
        System.out.println("secondo acquisto: " + p.spendi(COSTO_POZIONE));
        System.out.println("monete: " + p.getMonete());
        System.out.println("terzo acquisto: " + p.spendi(COSTO_POZIONE));
        System.out.println("monete: " + p.getMonete());
        System.out.println("quarto acquisto: " + p.spendi(COSTO_POZIONE));
        System.out.println("monete: " + p.getMonete());
    }
    
    
}
