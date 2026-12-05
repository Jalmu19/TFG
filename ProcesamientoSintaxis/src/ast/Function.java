package ast;

import java.util.LinkedList;

public class Function extends Instruccion{
    private Type returnType;
    private LinkedList<Instruccion> instr;
    private String name;
    //TODO: Esto no se si es correcto como lista de declaraciones o crear un nuevo nodo parámetro
    private LinkedList<Declaracion> params;

    public Function(LinkedList<Instruccion> instr,LinkedList<Declaracion> params, Type returnType, String name ){
        this.instr = instr;
        this.params = params;
        this.returnType = returnType;
        this.name = name;
    }
    @Override
    public String toString(){
        String sol = "FUNC " + this.name+ "Return " + this.returnType + " Parámetros: ";
        for(Declaracion d : this.params){
            sol += d.toString() + " ";
        }
        sol += "\n";
        sol += "Instrucciones: \n";
        for (Instruccion i : this.instr){
            sol += i.toString();
        }
        sol += "\n";

        return sol;
    }

    @Override
    public KindI kind() {
        return KindI.FUNCION;
    }
}
