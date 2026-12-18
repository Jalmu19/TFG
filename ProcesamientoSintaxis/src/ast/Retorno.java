package ast;

public class Retorno extends Instruccion {
    private E returnValue;

    public Retorno(E returnValue){
        this.returnValue = returnValue;
    }

    public Retorno(){

    }

    @Override
    public String toString(){
        return "Return " + this.returnValue + "\n";
    }

    @Override
    public KindI kind() {
        return KindI.RET;
    }
}
