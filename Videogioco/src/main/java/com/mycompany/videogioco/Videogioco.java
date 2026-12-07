/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.videogioco;

/**
 *
 * @author marco
 */
public class Videogioco {
    private String titolo;
    private int prezzoBase;
    
public Videogioco(String titolo, int prezzoBase){
    this.titolo=titolo;
    this.prezzoBase=prezzoBase;

}

public String getTitolo(){
    return titolo;
}

public int calcolaprezzo(){
    return prezzoBase;
}
}
