package ast;

public class Declaracion extends Instruccion {
  private String name;
  private Type type;
  
  public Declaracion(Type type, String name) {
   this.type = type;
   this.name = name;
  }

  @Override
  public KindI kind() {
      return KindI.DECLARACION;
  }
  public String toString() {
      return "DECLARACION: " + this.type + " " + this.name + "\n";
  }

  public String getName(){
      return this.name;
  }
  public Type getType(){
        return this.type;
  }

}
