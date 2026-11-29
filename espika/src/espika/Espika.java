/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package espika;

/**
 *
 * @author marco
 */
public class Espika {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        String nome = "PIKACHU";
        int numero = 3;
        double valore = 2.5;
        
        String nomeCercato = "pikachu";
        
        boolean trovata = nome.equalsIgnoreCase(nomeCercato);
        double valoretotale = valore * numero;
        System.out.println("carta in collezione: " + nome);
        System.out.println("nome cercato: " + nomeCercato);
        System.out.println("carta trovata: " + trovata);
        System.out.println("copie: " + numero);
        System.out.println("valore totale: " + valoretotale + "euro");
    }
    
}
