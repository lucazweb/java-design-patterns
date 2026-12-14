package com.ds.behavioral.observer;

public class Email {
    public static void enviarEmail(Observer observer, String mensagem) {
        System.out.println("-------------------------------------------------------------- \n");
        System.out.printf("E-mail enviado para %s - %s \n ", observer.getNome(), observer.getEmail());
        System.out.printf("Mensagem: %s \n", mensagem);
    }
}
