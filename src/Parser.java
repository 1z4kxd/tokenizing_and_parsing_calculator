import java.util.List;

public class Parser {
    List<Token> tokens;
    int pos = 0;

    Parser(List<Token> tokens) {
        this.tokens = tokens;
    }

    Token current() {
        return tokens.get(pos);
    }

    void increment() {pos++;}

    public double parseAddSub() {
        double result = parseTerm();

        while(current().type == TokenType.PLUS || current().type == TokenType.MINUS) {
            if(current().type == TokenType.PLUS) {
                increment();
                result += parseTerm();
            }
            else {
                increment();
                result -= parseTerm();
            }
        }
        return result;
    }

    public double parseTerm() {
        double result = parseFactor();

        while(current().type == TokenType.MULTIPLY || current().type == TokenType.DIVIDE) {
            if(current().type == TokenType.MULTIPLY) {
                increment();
                result *= parseFactor();
            }
            else {
                increment();
                result /= parseFactor();
            }
        }
        return result;
    }

    private double parseFactor() {
        Token t = current();
        if (t.type == TokenType.NUMBER) {
            increment();
            return t.value;
        }
        throw new RuntimeException("Expected a number!");
    }
}
