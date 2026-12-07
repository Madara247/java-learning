/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pokemon;

/**
 *
 * @author marco
 */
public class PokemonCorazzato extends Pokemon {
    private int armatura;

    public PokemonCorazzato(String Name, int Hp, int armatura) {
        super(Name, Hp);
        this.armatura = armatura;
    }
    
    @Override
    public void subisciDanno(int danno){
        if(danno <= armatura){
            return;
        }
        int DannoEffettivo = danno - armatura;
        super.subisciDanno(DannoEffettivo);
    }
}
