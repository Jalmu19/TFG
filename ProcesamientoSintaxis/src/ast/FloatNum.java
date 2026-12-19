package ast;

public class FloatNum extends E{

    private String val;

    public FloatNum(String valor){
        System.out.println("Creando FloatNum");
        this.val = valor;
    }

    @Override
    public String toString(){
        return this.val;
    }

    @Override
    public KindE kind() {
        return KindE.FLOAT;
    }
}
