package ast;
import java.util.LinkedList;

public class Condicional extends Instruccion {
  private E condicion;
  private LinkedList<Instruccion> inst_IF;
  private LinkedList<Instruccion> inst_ELSE;
  private LinkedList<Elif> inst_ELIF;

public Condicional(E condicion, LinkedList<Instruccion> inst_IF, LinkedList<Instruccion> inst_ELSE, LinkedList<Elif> inst_ELIF) {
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
    //Elif's que pueda haber
    for(Elif e : this.inst_ELIF) {
        value += e.toString();
    }

    value += "ELSE:\n";
    for(Instruccion instr : this.inst_ELSE) {
       value += "   " + instr.toString();
    }
    value += "ENDIF\n";
    return value;
  }  
}

