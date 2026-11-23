
package Domain;

import org.junit.jupiter.api.Test;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

public class MedlemTest {

    @Test
    void testOpretMedlem() {

        LocalDate dato = LocalDate.of(2005, 5, 15);

        Medlem medlem = new Medlem(
                "Peter",
                "Køge",
                1,
                dato,
                AktivitetsType.MOTIONIST
        );

        assertNotNull(medlem);
    }

    @Test
    void testMedlemmetsNavn() {
        Medlem medlem = new Medlem(
                "Peter", "Køge", 1,
                LocalDate.of(2005, 5, 15),
                AktivitetsType.MOTIONIST
        );

        assertEquals("Peter", medlem.getName());
    }
    @Test
    void testOpretJuniorMedlem() {
        Medlem medlem = new Medlem(
                "Sara", "Greve", 2,
                LocalDate.now().minusYears(17),
                AktivitetsType.MOTIONIST
        );

        assertNotNull(medlem);
    }
    @Test
    void testToForskelligeMedlemmer() {
        Medlem medlem1 = new Medlem(
                "Peter", "Køge", 1,
                LocalDate.of(2005, 5, 15),
                AktivitetsType.MOTIONIST
        );

        Medlem medlem2 = new Medlem(
                "Sara", "Greve", 2,
                LocalDate.of(2008, 8, 20),
                AktivitetsType.MOTIONIST
        );

        assertNotSame(medlem1, medlem2);
        assertEquals("Peter", medlem1.getName());
        assertEquals("Sara", medlem2.getName());
    }
}
