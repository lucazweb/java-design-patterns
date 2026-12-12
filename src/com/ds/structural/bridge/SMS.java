package com.ds.structural.bridge;

public class SMS implements CanalDeEnvioInterface {
    @Override
    public void enviarMensagem(String assunto, String mensagem) {
        System.out.println("Mensagem enviada por SMS");
        System.out.printf("Assunto: %s \n", assunto);
        System.out.println("-------------------------");
        System.out.printf("MENSAGEM: %s \n", mensagem);
    }
}
