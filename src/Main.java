public class Main {
    public static void main(String[] args) {
        // Исходные данные
        int ticketPrice = 13676;

        // Расчет бонусных миль (1 миля за каждые 20 рублей)
        int bonusMiles = ticketPrice / 20;

        // Вывод результата
        System.out.println("Начислено бонусных миль: " + bonusMiles);
    }
}