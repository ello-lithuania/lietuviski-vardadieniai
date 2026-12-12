package lt.dovanasuvardu.vardadieniai;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.MonthDay;
import org.junit.jupiter.api.Test;

class VardadieniaiTest {

    @Test
    void calendarHasEveryDay() {
        assertEquals(366, Vardadieniai.calendar().size());
        int[] days = {31, 29, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
        for (int m = 1; m <= 12; m++) {
            assertEquals(days[m - 1], Vardadieniai.month(m).size(), "month " + m);
        }
    }

    @Test
    void lookups() {
        assertTrue(Vardadieniai.namesOn(11, 9).contains("Teodoras"));
        assertTrue(Vardadieniai.namesOn(2, 30).isEmpty());
        assertTrue(Vardadieniai.daysFor("TEODORAS").contains(MonthDay.of(11, 9)));
        assertTrue(Vardadieniai.daysFor("nera-tokio-vardo").isEmpty());
        assertEquals("azuolas", Vardadieniai.fold(" Ąžuolas "));
        assertEquals("sausio 1 d.", Vardadieniai.formatDate(1, 1));
        assertFalse(Vardadieniai.today().isEmpty());
        assertFalse(Vardadieniai.tomorrow().isEmpty());
    }
}
