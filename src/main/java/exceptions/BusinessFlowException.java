package exceptions;

@SuppressWarnings("serial")
public class BusinessFlowException extends FrameworkException{
    public BusinessFlowException(String message) {
        super(message);
    }
}
