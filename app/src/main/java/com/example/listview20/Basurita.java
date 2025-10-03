package com.example.listview20;

import java.util.ArrayList;

public class Basurita
{
    private ArrayList<String> cadenitas;

    //un contrscutor sirve para inicializar un objeto
    public Basurita(){
        cadenitas = new ArrayList<>();
        cadenitas.add("sumajestad");
        cadenitas.add("febrero");
        cadenitas.add("marzo");
        cadenitas.add("abril");
        cadenitas.add("mayo");
        cadenitas.add("junio");
        cadenitas.add("julio");
        cadenitas.add("agosto");
        cadenitas.add("septiembre");
        cadenitas.add("octubre");
        cadenitas.add("noviembre");
        cadenitas.add("diciembre");
    }
    //lo regreso
    public ArrayList<String> regreso(){
        return cadenitas;
    }
}
