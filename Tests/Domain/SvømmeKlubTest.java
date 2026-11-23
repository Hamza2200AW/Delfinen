
package Domain;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SvømmeKlubTest {

    @Test
    void testNyKlubErTom() {

        SvømmeKlub klub = new SvømmeKlub();

        assertEquals(0, klub.getMedlemmer().size());
    }
}
