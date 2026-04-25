package lld.amazonlocker;

import java.util.Random;

public class OTPGenerator {
    private static final Random RANDOM = new Random();

    public static String generate() {
        return String.format("%06d", RANDOM.nextInt(1000000));
    }
}
