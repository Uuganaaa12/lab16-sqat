package mn.edu.must.sqat;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/** finalPrice-ийн шинж чанарыг 1000 санамсаргүй оролтоор шалгана. */
class TicketPricingPropertyTest {

    private static final int RUNS = 1000;
    private static final long SEED = 16;

    private final TicketPricing tp = new TicketPricing();
    private final Random random = new Random(SEED);

    @Test
    @DisplayName("Үнэ хэзээ ч сөрөг биш")
    void priceIsNeverNegative() {
        for (int i = 0; i < RUNS; i++) {
            int age = random.nextInt(121);
            boolean weekend = random.nextBoolean();
            int groupSize = 1 + random.nextInt(50);
            assertTrue(tp.finalPrice(age, weekend, groupSize) >= 0,
                    "age=" + age + " weekend=" + weekend + " groupSize=" + groupSize);
        }
    }

    @Test
    @DisplayName("Бүлгийн үнэ хөнгөлөлтгүй үнээс их биш")
    void groupPriceIsNotHigher() {
        for (int i = 0; i < RUNS; i++) {
            int age = random.nextInt(121);
            boolean weekend = random.nextBoolean();
            int small = 1 + random.nextInt(9);
            int large = 10 + random.nextInt(41);
            assertTrue(tp.finalPrice(age, weekend, large) <= tp.finalPrice(age, weekend, small),
                    "age=" + age + " weekend=" + weekend + " groupSize=" + small + "/" + large);
        }
    }

    @Test
    @DisplayName("Амралтын өдрийн үнэ энгийн өдрийнхөөс бага биш")
    void weekendPriceIsNotLower() {
        for (int i = 0; i < RUNS; i++) {
            int age = random.nextInt(121);
            int groupSize = 1 + random.nextInt(50);
            assertTrue(tp.finalPrice(age, true, groupSize) >= tp.finalPrice(age, false, groupSize),
                    "age=" + age + " groupSize=" + groupSize);
        }
    }
}
