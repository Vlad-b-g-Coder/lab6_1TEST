package app;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class LogoServiceTest {

    private final LogoService service = new LogoService();

    @org.testng.annotations.Test
    void buildReturnsEightLines() {
        assertEquals(8, service.build().lines().size());
    }

    @Test
    void buildReturnsTwoRings() {
        assertEquals(2, service.build().rings().size());
    }

    @Test
    void firstLineIsClosedHexagon() {
        Logo.Line first = service.build().lines().get(0);
        assertTrue(first.closed());
        assertEquals(6, first.points().length);
    }
}
