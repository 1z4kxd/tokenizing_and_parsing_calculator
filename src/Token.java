import java.util.List;

enum TokenType {
    NUMBER, PLUS, MINUS, MULTIPLY, DIVIDE, EOF
}
public class Token {
    TokenType type;
    double value;

    Token(TokenType type, double value) {
        this.type = type;
        this.value = value;
    }

    Token(TokenType type) {
        this.type = type;
    }
}
