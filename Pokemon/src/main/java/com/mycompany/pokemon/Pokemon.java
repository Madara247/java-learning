/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.pokemon;

/**
 *
 * @author marco
 */
public class Pokemon {
    private int Hp = 0;
    private String Name;
    
public Pokemon(String Name, int Hp){
    this.Name = Name;
    this.Hp = Hp;
    }
public String GetNome(){
return Name;

}
public int GetHp(){
return Hp;
}

public void subisciDanno(int danno) {
    if (danno <= 0) {
        return;
    }

    if (danno >= Hp) {
        Hp = 0;
    } else {
        Hp = Hp - danno;
    }
}
}
