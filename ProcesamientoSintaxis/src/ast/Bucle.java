package ast;

import java.util.LinkedList;

public abstract class Bucle extends Instruccion{
    private E condicion;
    private LinkedList<Instruccion> inst;
    private KindBucle type;

    public Bucle(KindBucle type, LinkedList<Instruccion> inst, E condicion){
        this.condicion = condicion;
        this.type = type;
        this.inst = inst;
    }

    @Override
    public KindI kind() {
       return KindI.BUCLE;
    }

    public E getCondicion(){
        return this.condicion;
    }

    public LinkedList<Instruccion> getInst(){
        return this.inst;
    }
}
