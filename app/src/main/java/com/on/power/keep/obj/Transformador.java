package com.on.power.keep.obj;

import java.lang.reflect.Array;
import java.util.ArrayList;

public class Transformador {

    private int id;

    private String nome;

    public Transformador(){}

    public Transformador(int id, String nome){
        this.id = id;
        this.nome = nome;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public static ArrayList<Transformador> getLista(){
        ArrayList<Transformador> result = new ArrayList<Transformador>();
        for (int i = 0; i <= 30; i++){
            result.add(new Transformador(i, "Transformador " + i));
        }
        return result;
    }
}
