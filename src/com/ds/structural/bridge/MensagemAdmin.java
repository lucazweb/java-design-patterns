package com.ds.structural.bridge;

public class MensagemAdmin extends Mensagem {

    public MensagemAdmin(CanalDeEnvioInterface canal) {
        super(canal);
    }

    public void enviar() {
        System.out.println("Mensagem enviada pelo ADMINISTRADOR");
        this.canal.enviarMensagem(this.assunto, this.mensagem);
    }
}

