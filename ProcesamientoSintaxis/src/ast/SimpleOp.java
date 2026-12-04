package ast;

public class SimpleOp extends E {
    private String name;
    private KindOp1 op;


    public SimpleOp(String id, KindOp1 op){
        this.name = id;
        this.op = op;
    }

    @Override
    public KindE kind() {
        return KindE.SIMPLEOP;
    }

    @Override
    public String toString() {
        return "OP SIMPLE:" + this.op +" TO: " + this.name;
    }
}
