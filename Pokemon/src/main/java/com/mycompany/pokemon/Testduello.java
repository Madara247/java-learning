package com.mycompany.pokemon;

public class Testduello {
    public static void main(String[] args) {
        Pokemon pikachu = new Pokemon("Pikachu", 20);
        Pokemon onix = new PokemonCorazzato("Onix", 20, 3);

        System.out.println("HP iniziali");
        System.out.println("Pikachu: " + pikachu.GetHp());
        System.out.println("Onix: " + onix.GetHp());

        int[] colpi = {8, 2, 50};

        for (int i = 0; i < colpi.length; i++) {
            int danno = colpi[i];

            pikachu.subisciDanno(danno);
            onix.subisciDanno(danno);

            System.out.println("Dopo il colpo da " + danno);
            System.out.println("Pikachu: " + pikachu.GetHp());
            System.out.println("Onix: " + onix.GetHp());
        }
    }
}