package org.lessons.java.security;

import java.util.Scanner;

public class PasswordGenerator {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Inserisci il nome: ");
        String nome = in.nextLine();

        System.out.println("Inserisci il cognome: ");
        String cognome = in.nextLine();

        System.out.println("Inserisci il colore preferito: ");
        String colore = in.nextLine();

        System.out.println("Inserisci il giorno di nascita: ");
        int giorno = in.nextInt();

        System.out.println("Inserisci il mese di nascita: ");
        int mese = in.nextInt();

        System.out.println("Inserisci l'anno di nascita: ");
        int anno = in.nextInt();

        System.out.println(nome + "-" + cognome + "-" + colore + "-" + (giorno + mese + anno));

        in.close();
    }
}
