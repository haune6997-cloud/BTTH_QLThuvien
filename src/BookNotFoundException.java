public class BookNotFoundException extends Exception {
    private static final long serialVersionUID = 1L;

    public BookNotFoundException(String ma) {
        super("Khong tim thay sach co ma " + ma);
    }
}
