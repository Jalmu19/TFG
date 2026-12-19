package ast;

public class DeclVal extends Declaracion{
    private E val;

    public DeclVal(Type type, String name, E val) {
        super(type,name);
        this.val = val;
    }

    @Override
    public String toString() {
        String ret;
        ret = "DECLARACION: " + this.getType() + " " + this.getName() +" VALUE: " + this.val.toString() + "\n";
        return ret;
    }
}
