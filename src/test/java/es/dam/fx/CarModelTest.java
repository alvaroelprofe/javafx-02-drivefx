package es.dam.fx;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class CarModelTest {
    @Test void braking() {
        var c = new CarModel();
        c.step(.05, true, false, 0, 180);
        assertTrue(c.speed>0);
        c.step(.05, false, true, 0, 180);
        assertEquals(0, c.speed);
    }
    @Test void wall() {
        assertTrue(CarModel.blocked(360, 200));
        assertFalse(CarModel.blocked(100, 365));
    }
    @Test void checkpoint() {
        assertEquals(0, CarModel.zone(650, 365));
        assertEquals( - 1, CarModel.zone(300, 365));
    }
}
