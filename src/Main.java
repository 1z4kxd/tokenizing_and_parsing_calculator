import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your expression: ");

        String equation = sc.nextLine();

        Lexer lexer = new Lexer(equation);
        List<Token> tokens = lexer.tokenize();

        Parser parser = new Parser(tokens);
        double result = parser.parseAddSub();

        System.out.println(equation + " = " + result);
    }
}