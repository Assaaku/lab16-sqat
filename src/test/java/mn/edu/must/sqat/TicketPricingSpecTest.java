package mn.edu.must.sqat;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

class TicketPricingSpecTest {

    private final TicketPricing tp = new TicketPricing();

    @ParameterizedTest
    @CsvSource({
        "0, 0",
        "1, 0",
        "4, 0",
        "5, 0",
        "6, 5000",
        "7, 5000",
        "16, 5000",
        "17, 5000",
        "18, 10000",
        "19, 10000",
        "63, 10000",
        "64, 10000",
        "65, 4000",
        "66, 4000",
        "119, 4000",
        "120, 4000"
    })
    void basePriceAtBoundaries(int age, int expected) {
        assertEquals(expected, tp.basePrice(age));
    }

    @ParameterizedTest
    @ValueSource(ints = {-1, 121})
    void rejectsInvalidAge(int age) {
        assertThrows(
            IllegalArgumentException.class,
            () -> tp.basePrice(age)
        );
    }

    @ParameterizedTest
    @ValueSource(ints = {-1, 0})
    void rejectsInvalidGroup(int groupSize) {
        assertThrows(
            IllegalArgumentException.class,
            () -> tp.finalPrice(30, false, groupSize)
        );
    }

    @ParameterizedTest
    @CsvSource({
        "1, 10000",
        "2, 10000",
        "8, 10000",
        "9, 10000",
        "10, 8500",
        "11, 8500"
    })
    void groupPriceAtBoundaries(int groupSize, int expected) {
        assertEquals(expected, tp.finalPrice(30, false, groupSize));
    }

    @ParameterizedTest
    @CsvSource({
        "1, 12000",
        "10, 10200"
    })
    void weekendPrice(int groupSize, int expected) {
        assertEquals(expected, tp.finalPrice(30, true, groupSize));
    }
}
