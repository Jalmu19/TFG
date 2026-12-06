package ast;

public class EBin extends E {
   private E opnd1;
   private E opnd2;
   private BinOps op;	

   public EBin(BinOps op, E opnd1, E opnd2) {
     this.op = op;
     this.opnd1 = opnd1;
     this.opnd2 = opnd2;
   }

   public E opnd1() {return opnd1;}

   public E opnd2() {return opnd2;}

   public KindE kind() { return KindE.EBIN; }

   public String toString() {
        String opstr = "";

        //MAS, MENOS, MULTI, DIV,
        //                    IGUALIGUAL, DISTINTO, MENOR, MAYOR, MENORI, MAYORI;
        switch(op) {
            case BinOps.MAS:
                opstr = "MAS";
                break;
            case BinOps.MENOS:
                opstr = "MENOS";
                break;
            case BinOps.MULTI:
                opstr = "MULTIPLICACION";
                break;
            case BinOps.DIV :
                opstr = "DIVISION";
                break;
            case BinOps.IGUALIGUAL:
                opstr = "IGUAL QUE";
                break;
            case BinOps.DISTINTO:
                opstr = "DISTINTO DE";
                break;
            case BinOps.MENOR :
                opstr = "MENOR";
                break;
            case BinOps.MAYOR :
                opstr = "MAYOR";
                break;
            case BinOps.MENORI :
                opstr = "MENOR IGUAL";
                break;
            case BinOps.MAYORI :
                opstr = "MAYOR IGUAL";
                break;
        }
        return opnd1 + " " + opstr + " " + opnd2;
    }
  
  
}
