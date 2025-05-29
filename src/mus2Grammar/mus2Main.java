import java.io.IOException;
import org.stringtemplate.v4.*;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.tree.*;

public class mus2Main {
   public static void main(String[] args) {
      try {
         if (args.length < 1) {
            System.err.println("Usage: java mus2Main <filename>");
            System.exit(1);
         }
         
         // get file base name
        String fileName = args[0];
        if (!fileName.endsWith(".mus")) {
            System.err.println("Error: File must have .mus extension");
            System.exit(1);
        }   

        fileName = new java.io.File(fileName).getName();
        fileName = fileName.substring(0, fileName.length() - 4);
        
        
         // create a CharStream that reads from file:
         CharStream input = CharStreams.fromFileName(args[0]);
         
         // create a lexer that feeds off of input CharStream:
         mus2Lexer lexer = new mus2Lexer(input);
         
         // create a buffer of tokens pulled from the lexer:
         CommonTokenStream tokens = new CommonTokenStream(lexer);
         
         // create a parser that feeds off the tokens buffer:
         mus2Parser parser = new mus2Parser(tokens);

         ParseTree tree = parser.main();
         if (parser.getNumberOfSyntaxErrors() != 0) {
            System.err.println("Syntax errors detected. Exiting.");
            System.exit(1);
         }
         
         // analize
         // Analyzer visitor0 = new Analyzer();
         // if (visitor0.visit(tree)) {
         //   System.out.println("Não houve erros!");
         //}
         
         // compile
         mus2Compiler compiler = new mus2Compiler();
         ST code = compiler.visit(tree);
         // write to file
	   //String outputFileName = fileName + ".cpp";
         //java.io.FileWriter fileWriter = new java.io.FileWriter(outputFileName);
         //fileWriter.write(code.render());
         //fileWriter.close();
         
         //System.out.println("Compilation successful! Output written to " + outputFileName);
         
      
		System.out.println(code.render());
	}
      catch(IOException e) {
         e.printStackTrace();
         System.exit(1);
      }
      catch(RecognitionException e) {
         e.printStackTrace();
         System.exit(1);
      }
   }
}
