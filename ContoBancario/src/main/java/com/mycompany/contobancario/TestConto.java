/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */
package com.mycompany.contobancario;

/**
 *
 * @author marco
 */
public class TestConto {

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        ContoBancario m = new ContoBancario("Marco", 50);
        ContoBancario a = new ContoBancario("Anna", 55);
        
        System.out.println("intestatario: "+ m.getIntestatario() + "Saldo attuale: "+ m.getSaldo());
        System.out.println("intestatario: "+ a.getIntestatario() + "Saldo attuale: "+ a.getSaldo());
        System.out.println(m.Preleva(20));
        System.out.println(a.Preleva(30));   
        System.out.println("intestatario: "+ m.getIntestatario() + "Saldo attuale: "+ m.getSaldo());
        System.out.println("intestatario: "+ a.getIntestatario() + "Saldo attuale: "+ a.getSaldo());
        m.Deposita(80);
        a.Deposita(100);
        System.out.println("intestatario: "+ m.getIntestatario() + "Saldo attuale: "+ m.getSaldo());
        System.out.println("intestatario: "+ a.getIntestatario() + "Saldo attuale: "+ a.getSaldo());
        System.out.println(m.Preleva(200));
        System.out.println(a.Preleva(300)); 
        System.out.println("Saldo finale di Marco: " + m.getSaldo());
        System.out.println("Saldo finale di Anna: " + a.getSaldo());        
    }
}
