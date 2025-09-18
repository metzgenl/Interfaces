public class ShortWordFilter implements Filter {
    @Override
    public boolean accept(Object x) {
        String word = String.valueOf(x);
        return word.length() < 5;
    }
}
