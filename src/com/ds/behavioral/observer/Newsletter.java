package com.ds.behavioral.observer;

import java.util.ArrayList;
import java.util.List;

public class Newsletter implements Subject {
    private final List<Observer> observers = new ArrayList<>();
    private final List<String> mensagens = new ArrayList<>();


    @Override
    public void registerObserver(Observer observer) {
        this.observers.add(observer);
    }

    @Override
    public void removeObserver(Observer observer) {
        this.observers.remove(observer);
    }

    @Override
    public void notifyObservers() {
        String ultimaMensagem = this.mensagens.get(this.mensagens.size() - 1);
        for (Observer o : this.observers) {
            o.update(ultimaMensagem);
        }
    }

    public void addMensagem(String mensagem) {
        this.mensagens.add(mensagem);
        this.notifyObservers();
    }
}
