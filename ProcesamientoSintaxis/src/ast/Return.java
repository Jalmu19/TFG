package ast;

public class Return extends Instruccion {
    private E returnValue;

    public Return(E returnValue){
        this.returnValue = returnValue;
    }

    public Return(){

    }

    @Override
    public String toString(){
        return "Return " + this.returnValue + "\n";
    }

    @Override
    public KindI kind() {
        return KindI.RETURN;
    }
}
