/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.videogioco;

/**
 *
 * @author marco
 */
public class VideogiocoUsato extends Videogioco {
    private int scontoEuro;
    
    public VideogiocoUsato(String titolo, int prezzoBase, int scontoEuro){
        super(titolo, prezzoBase);
        this.scontoEuro = scontoEuro;
    }
    
    @Override
    public int calcolaprezzo(){
       int prezzo = super.calcolaprezzo();
       int prezzofinale = prezzo - scontoEuro;
       if(prezzofinale < 0){
           return 0;
       }
       return prezzofinale;
    }
}
