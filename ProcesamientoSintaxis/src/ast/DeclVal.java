package ast;

public class DeclVal extends Declaracion{

    private String val;
    private Type type;
    private String name;

    public DeclVal(Type type, String name, String val) {
        super(type, name);
        this.val = val;
    }

    @Override
    public String toString() {
        String ret;
        ret = "DEC: " + this.type + " " + this.name +" VALUE: " + this.val + "\n";
        return ret;
    }
}
