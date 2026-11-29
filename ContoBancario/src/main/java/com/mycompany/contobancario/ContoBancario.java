/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.contobancario;

/**
 *
 * @author marco
 */
public class ContoBancario {
    private String intestatario;
    private int saldo;

public ContoBancario(String intestatario, int saldo){
    this.intestatario = intestatario;
    this.saldo = saldo;
}

public int getSaldo(){
    return saldo;
}
public String getIntestatario(){
    return intestatario;
}

public void Deposita(int importo){

    saldo = saldo + importo;
}

public boolean Preleva(int importo){
    if(saldo == 0 || saldo < importo){
        return false;
    }else{
        saldo = saldo - importo;
    }
    return true;
}
}
