package ast;

public class Float extends E{

    private float v;

    public Float(float v){
        this.v = v;
    }

    @Override
    public String toString(){
        return "FLOAT " + this.v;
    }

    @Override
    public KindE kind() {
        return KindE.FLOAT;
    }
}
