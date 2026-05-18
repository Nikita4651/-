public class Main {
    public static void main(String[] args) {

        BonusService service = new BonusService();

        int expected = 150; // ожидаемый результат на английском
        int actual = service.calcBonus(5_000, true); // actual - фактический результат на английском ( true- зарегестрированный)
        System.out.println("1. " + expected + " == ? == " + actual);


        expected = 50;
        actual = service.calcBonus(5_000, false); // Не зарегестрированный пользователь
        System.out.println("2, " + expected + " == ? == " + actual);
    }
}
