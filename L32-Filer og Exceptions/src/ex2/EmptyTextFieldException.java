package ex2;

public class EmptyTextFieldException extends RuntimeException {
    public enum TextFieldType{
        NAME,
        AGE
    }

    private TextFieldType type;

    public EmptyTextFieldException(TextFieldType type){
        this.type = type;
    }

    public TextFieldType getType() {
        return type;
    }
}
