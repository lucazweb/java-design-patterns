package com.ds.creational.singleton;

import java.util.ArrayList;

public interface Conexao {
    abstract public ArrayList<String> executeQuery(String query);
}
