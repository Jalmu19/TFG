package ast;

import java.util.LinkedList;

public class For extends Bucle{
    //5 mierdas: tipo(For), DeclVal, condicion, OpSimple|E0 (i++| i + 2), instrucciones
    //Cualquier bucle tiene tipo, condicion e instrucciones
    //los for añaden la declaracio con valor y el incremento

    private DeclVal var;
    //TODO: Ver fichero por hacer.txt, implementar que se pueda usar tambien i + 5
    private SimpleOp incremento;

    public For(KindBucle type, LinkedList<Instruccion> inst, E condicion, DeclVal var, SimpleOp incr) {
        super(type, inst, condicion);
        this.var = var;
        this.incremento = incr;
    }


    @Override
    public String toString(){
        String sol = "BUCLE For";

        sol += "( "+this.var.toString() + " " + this.getCondicion().toString()+ " " + this.incremento.toString() + " )" + "\n";
        for(Instruccion i : this.getInst()){
            sol += i.toString();
        }
        return sol + "\n";
    }
}
