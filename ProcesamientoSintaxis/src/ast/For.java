package ast;

import java.util.LinkedList;

public class For extends Bucle{
    //5 mierdas: tipo(For), DeclVal, condicion, OpSimple|E0 (i++| i + 2), instrucciones
    //Cualquier bucle tiene tipo, condicion e instrucciones
    //los for añaden la declaracio con valor y el incremento

    private DeclVal var;
    //TODO: Esto no tiene sentido, debe ser o una EBin o una SimpleOp
    private ASTNode incremento;

    public For(KindBucle type, LinkedList<Instruccion> inst, E condicion, DeclVal var, ASTNode incr) {
        super(type, inst, condicion);
        this.var = var;
        this.incremento = incr;
    }


    @Override
    public String toString(){
        String tipo = "", sol = "BUCLE ";

        sol += "For " + this.getCondicion().toString()+ " " + "\n";
        for(Instruccion i : this.getInst()){
            sol += i.toString();
        }
        return sol + "\n";
    }
}
