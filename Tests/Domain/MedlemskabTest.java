package Domain;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

public class MedlemskabTest
{
    @Test
    void testNytMedlemskabIkkeBetalt() {
        Medlemsskab medlemskab = new Medlemsskab(
                medlemsType.AKTIV,
                ActivityType.MOTIONIST,
                LocalDate.now()
        );

        assertFalse(medlemskab.isPaid());
    }
}
