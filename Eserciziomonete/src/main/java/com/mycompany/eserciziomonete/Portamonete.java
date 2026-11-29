/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.eserciziomonete;

/**
 *
 * @author marco
 */
public class Portamonete {
    private int monete = 0;
    
    public void raccogli(int ... quantita){
        for(int i = 0; i<quantita.length; i++){
           int valore = quantita[i];
           monete = valore + monete;
        }
    }
    public int getMonete(){
    return monete;
    }
    
    public boolean spendi(int costo){
        
        if(costo <= 0 || monete < costo){
            return false;
        }else{
            monete = monete - costo;
            
        }
        return true;
    }
}
