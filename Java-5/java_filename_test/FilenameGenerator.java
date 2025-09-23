import java.util.Random;

public class FilenameGenerator {
    private Random random = new Random();
    private static final String ALLOWED_CHARS = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_";

    public String generate(int length) {
        if (length < 8) {
            throw new IllegalArgumentException("Длина имени должна быть не меньше 8 символов");
        }

        StringBuilder sb = new StringBuilder(length);
        for (int i = 0; i < length; i++) {
            int idx = random.nextInt(ALLOWED_CHARS.length());
            sb.append(ALLOWED_CHARS.charAt(idx));
        }
        return sb.toString();
    }
}
