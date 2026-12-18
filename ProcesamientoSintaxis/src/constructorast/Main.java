package constructorast;

import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import alex.AnalizadorLexicoTiny;

public class Main {
   public static void main(String[] args) throws Exception {
       //java -cp jflex.jar jflex.Main lexer.l
       //mover a alex/

       //java -cp cup.jar java_cup.Main -parser ConstructorAST -symbols ClaseLexica -nopositions Tiny.cup
       //mover a constructorAST/
       //javac -cp "../cup.jar" src\alex\*.java src\ast\*.java src\constructorast\*.java src\errors\*.java
       //ver los fallos

     Reader input = new InputStreamReader(new FileInputStream(args[0]));
	 AnalizadorLexicoTiny alex = new AnalizadorLexicoTiny(input);
	 ConstructorAST constructorast = new ConstructorAST(alex);
	 System.out.println(constructorast.parse().value);
 }
}   
   
