package mn.edu.must.sqat;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

class TicketPricingMutationTest {

    private final TicketPricing tp = new TicketPricing();

    @ParameterizedTest
    @CsvSource({
        "0, true, 1, 0",
        "5, true, 10, 0",
        "6, true, 1, 6000",
        "17, false, 10, 4250",
        "17, true, 10, 5100",
        "65, true, 1, 4800",
        "120, false, 10, 3400",
        "120, true, 10, 4080"
    })
    void pricingAcrossAgeGroups(
        int age, boolean weekend, int groupSize, int expected
    ) {
        assertEquals(expected, tp.finalPrice(age, weekend, groupSize));
    }

    @ParameterizedTest
    @ValueSource(ints = {-1, 121})
    void finalPriceRejectsInvalidAge(int age) {
        assertThrows(
            IllegalArgumentException.class,
            () -> tp.finalPrice(age, false, 1)
        );
    }

    @ParameterizedTest
    @ValueSource(ints = {10, 11, 100, Integer.MAX_VALUE})
    void largeGroupDiscount(int groupSize) {
        assertEquals(8500, tp.finalPrice(30, false, groupSize));
    }
}
