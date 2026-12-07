/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.videogioco;

/**
 *
 * @author marco
 */
public class TestNegozio {
    public static void main(String[] args){
    Videogioco[] carrello = {
    new Videogioco("Mario Kart", 50),
    new VideogiocoUsato("Pokémon Nero", 45, 15),
    new VideogiocoUsato("Brain Training", 8, 10)
    };
    int totale = 0;
    for(int i=0; i<carrello.length; i++ ){
    Videogioco gioco = carrello[i];
    int prezzo = gioco.calcolaprezzo();
    
    System.out.println("il gioco "+ gioco.getTitolo() + " costa: " + prezzo + "euro");
    totale = totale + prezzo;
    
    }
    
    System.out.println("Totale: " + totale + " €");
    }
}
