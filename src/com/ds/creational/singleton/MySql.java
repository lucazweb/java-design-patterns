package com.ds.creational.singleton;

import java.util.ArrayList;

public class MySql implements Conexao {
    private static final MySql instance = new MySql();
    private String host;
    private String user;
    private String password;

    private MySql() {
        this.host = "mysql:host=localhost;dbname=database";
        this.user = "admin";
        this.password = "123pass";
    }

    public static MySql getInstance() {
       return instance;
    }

    @Override
    public ArrayList<String> executeQuery(String query) {
        System.out.printf("A query \n %s \n foi executada com sucesso \n", query);
        return null;
    }

    public void setHost(String host) {
        this.host = host;
    }

    public void setUser(String user){
        this.user = user;
    }

    public void setPassword(String password){
        this.password = password;
    }

    public void info() {
        System.out.printf("host: %s \n", this.host);
        System.out.printf("user: %s \n", this.user);
        System.out.printf("password: %s \n \n", this.password);
    }
}
