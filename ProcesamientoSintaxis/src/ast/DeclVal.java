package ast;

public class DeclVal extends Declaracion{
    private String val;

    public DeclVal(Type type, String name, String val) {
        super(type,name);
        this.val = val;
    }

    @Override
    public String toString() {
        String ret;
        ret = "DEC: " + this.getType() + " " + this.getName() +" VALUE: " + this.val + "\n";
        return ret;
    }
}
