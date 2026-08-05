import java.util.ArrayList;
import java.util.List;

public class Lexer {
    String input;
    int pos = 0;
    Lexer(String input) {
        this.input = input;
    }

    List<Token> tokenize() {
        List<Token> tokens = new ArrayList<>();
        while (pos < input.length()) {
            char c = input.charAt(pos);
            if (Character.isWhitespace(c)) {
                pos++;
                continue;
            }
            if (Character.isDigit(c)) {
                tokens.add(new Token(TokenType.NUMBER, parseNumber()));
            }
            else {
                switch (c) {
                    case '+': tokens.add(new Token(TokenType.PLUS)); break;
                    case '-': tokens.add(new Token(TokenType.MINUS)); break;
                    case '*': tokens.add(new Token(TokenType.MULTIPLY)); break;
                    case '/': tokens.add(new Token(TokenType.DIVIDE)); break;
                    default: throw new RuntimeException("Unexpected symbol: " + c);
                }
                pos++;
            }
        }
        tokens.add(new Token(TokenType.EOF));
        return tokens;
    }

    private double parseNumber() {
        int start = pos;
        while (pos < input.length() && (Character.isDigit(input.charAt(pos)) || input.charAt(pos) == '.')) {
            pos++;
        }
        return Double.parseDouble(input.substring(start, pos));
    }
}
