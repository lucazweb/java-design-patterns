package com.ds.creational.singleton;

public class Session {
    private Session instance;

    private Session() {
        this.instance = new Session();
    }

    public Session getInstance() {
        if (this.instance != null) {
            this.instance = new Session();
        };

        return this.instance;
    }
}
