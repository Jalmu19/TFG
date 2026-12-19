package ast;

public class Retorno extends Instruccion {
    private E returnValue;

    public Retorno(E returnValue){
        this.returnValue = returnValue;
    }

    public Retorno(){}

    @Override
    public String toString(){
        return this.returnValue != null ? "Return " + this.returnValue + "\n" : "Return vacio\n";
    }

    @Override
    public KindI kind() {
        return KindI.RET;
    }
}
