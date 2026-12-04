package ast;

import java.util.LinkedList;

public class Bucle extends Instruccion{
    private E condicion;
    private LinkedList<Instruccion> inst;
    private KindBucle type;

    public Bucle(KindBucle type, LinkedList<Instruccion> inst, E condicion){
        this.condicion = condicion;
        this.type = type;
        this.inst = inst;
    }
    @Override
    public String toString(){
        String tipo = "", sol = "BUCLE ";

        switch (this.type){
            case KindBucle.FOR :
                tipo = "For ";
                break;
            case KindBucle.WHILE:
                tipo = "While ";
                break;
        }

        sol += tipo + condicion.toString()+ " " + "\n";
        for(Instruccion i : this.inst){
            sol += i.toString();
        }
        return sol + "\n";
    }

    @Override
    public KindI kind() {
       return KindI.BUCLE;
    }
}
