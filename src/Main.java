public class Main {
    public static void main(String[] args) {
        int ticketPrice = 13676;   // цена билета
        int bonusPrice = 20;  // количество рублей для получения одной бонусной мили

        int bonusMiles = ticketPrice / bonusPrice; // начисленные бонусные мили
        System.out.println("Количество полученных бонусных миль: " + bonusMiles);
    }
}