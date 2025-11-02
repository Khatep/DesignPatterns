package factory;

import java.time.Instant;
import java.time.temporal.ChronoUnit;

public class Factory {
    public static void main(String[] args) {
        Instant today = Instant.now();
        Instant yesterday = today.minus(1, ChronoUnit.DAYS);

        System.out.println(today + " ");
        System.out.println(yesterday + " ");
    }

}
