package lld.practice.urlshortner;

public class Base62Encoder {
    private static final String CHARS = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";

    public static String encode(long number) {
        if (number == 0) return String.valueOf(CHARS.charAt(0));
        StringBuilder sb = new StringBuilder();
        while (number > 0) {
            sb.append(CHARS.charAt((int) (number % 62)));
            number /= 62;
        }
        return sb.reverse().toString();
    }

    public static long decode(String shortCode) {
        long result = 0;
        for (char ch : shortCode.toCharArray()) {
            result = result * 62 + CHARS.indexOf(ch);
        }
        return result;
    }

}
