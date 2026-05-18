import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class BonusServiceTest {

    @Test
    public void testq() {
        BonusService service = new BonusService();

        int expected = 150; // ожидаемый результат на английском
        int actual = service.calcBonus(5_000, true); // actual - фактический результат на английском ( true- зарегестрированный)
        //System.out.println("1. " + expected + " == ? == " + actual);

        Assertions.assertEquals(expected, actual);


    }

    @Test
    public void testw() {
        BonusService service = new BonusService();

        int expected = 50;
        int actual = service.calcBonus(5_000, false); // Не зарегестрированный пользователь
        System.out.println("2, " + expected + " == ? == " + actual);

        Assertions.assertEquals(expected, actual);
    }
}
