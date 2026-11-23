package Domain;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MedlemskabTest
{
    @Test
    void testNytMedlemskabIkkeBetalt() {
        Medlemsskab medlemskab = new Medlemsskab(
                medlemsType.AKTIV,
                AktivitetsType.MOTIONIST
        );

        assertFalse(medlemskab.isPaid());
    }
}
