package utils;

import java.util.concurrent.ThreadLocalRandom;

public class DataGenerator {
    public static String generateSearchQuery() {
        int randomNumber = ThreadLocalRandom.current().nextInt(10, 9999);
        return String.valueOf(randomNumber);
    }
}