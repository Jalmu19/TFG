package ast;
import java.util.LinkedList;

public class Condicional extends Instruccion {
  private E condicion;
  private LinkedList<Instruccion> inst_IF;
  private LinkedList<Instruccion> inst_ELSE;
  //TODO: Hacer LinkdeList<Elif>, puede haber mas de uno
  private Elif inst_ELIF;

public Condicional(E condicion, LinkedList<Instruccion> inst_IF, LinkedList<Instruccion> inst_ELSE, Elif inst_ELIF) {
   this.condicion = condicion;
   this.inst_IF = inst_IF;
   this.inst_ELSE = inst_ELSE;
   this.inst_ELIF = inst_ELIF;
  }
  public KindI kind() {
      return KindI.CONDICIONAL;
  }   
  public String toString() {
    String value = "";

    value += "IF " + this.condicion + ":\n";
    for(Instruccion instr : this.inst_IF) {
       value += "   " + instr.toString();
    }

    value += this.inst_ELIF.toString();

    value += "ELSE:\n";
    for(Instruccion instr : this.inst_ELSE) {
       value += "   " + instr.toString();
    }
    value += "ENDIF\n";
    return value;
  }  
}

