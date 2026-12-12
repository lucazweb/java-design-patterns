package com.ds.structural.bridge;

public class MensagemUsuario extends Mensagem {
    public MensagemUsuario(CanalDeEnvioInterface canal) {
        super(canal);
    }

    public void enviar() {
        System.out.println("Mensagem enviada pelo USUÁRIO");
        this.canal.enviarMensagem(this.assunto, this.mensagem);
    }
}
