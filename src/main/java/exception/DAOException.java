package exception;

/**
 * Исключение уровня доступа к данным (DAO)
 */
public class DAOException extends Exception {
    private static final long serialVersionUID = 1L;

    public DAOException(Throwable cause) {
        super(cause);
    }

    public DAOException(String message, Throwable cause) {
        super(message, cause);
    }

    /** Сообщение первопричины ошибки (для показа пользователю). */
    public String getRootMessage() {
        Throwable t = this;
        while (t.getCause() != null) {
            t = t.getCause();
        }
        return t.getMessage();
    }
}
