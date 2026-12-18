package ast;

import java.util.LinkedList;

public class Elif extends Instruccion{
    //TODO: No se si extiende de instruccion o de condicional

    private E condicion;
    private LinkedList<Instruccion> instr;

    public Elif(E condicion, LinkedList<Instruccion> lInst){
        this.condicion = condicion;
        this.instr = lInst;
    }

    public Elif(){

    }

    @Override
    public String toString() {
        String value = "";

        value += "ELIF " + this.condicion.toString() + ":\n";
        for(Instruccion i : this.instr) {
            value += i.toString();
        }

        value += "\n";

        return value;
    }

    @Override
    public KindI kind() {
        return null;
    }
}
