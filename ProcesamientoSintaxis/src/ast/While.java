package ast;

import java.util.LinkedList;

public class While extends Bucle{

    //3 mierdas: tipo(while), condicion y instrucciones
    //Ya esta en Bucle porque cualquier bucle lo tiene

    public While(KindBucle type, LinkedList<Instruccion> inst, E condicion) {
        super(type, inst, condicion);
    }

    @Override
    public String toString(){
        String tipo = "", sol = "BUCLE ";

        sol += "While " + this.getCondicion().toString()+ " " + "\n";
        for(Instruccion i : this.getInst()){
            sol += i.toString();
        }
        return sol + "\n";
    }
}
