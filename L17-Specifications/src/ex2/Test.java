package ex2;

import java.time.LocalDate;
import java.time.chrono.ChronoPeriod;
import java.time.temporal.ChronoUnit;

public class Test {
    public static void main(String[] args) {
        Rental rental1 = new Rental(1,500, 10, LocalDate.of(2021, 5, 25));
        Rental rental2 = new Rental(2, 1000, 20, LocalDate.of(2021, 6, 1));

        System.out.println(rental1.getTotalPrice());
        System.out.println(rental1.getEndDate());
        System.out.println(rental1.getStartDate().minusDays(1));
        System.out.println(rental2.getTotalPrice());
        System.out.println(rental2.getEndDate());
        System.out.println(rental2.getStartDate().minusDays(1));

        System.out.println(ChronoPeriod.between(rental1.getEndDate(), rental2.getStartDate()));
        System.out.println(ChronoUnit.DAYS.between(rental1.getEndDate(), rental2.getStartDate()));
    }
}
