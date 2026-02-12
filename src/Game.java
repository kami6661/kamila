import java.util.Scanner;

public class Game {
    public static void main(String[] args) {
        int step = 0;
        int personX;
        int personY;
        int personLive = 3;
        int sizeBoard = 5;
        personX = 1 + sizeBoard / 2;
        personY = 1 + sizeBoard / 2;
        step -= 10; // эквивалентно: step = step - 10
        step *= 5; // эквивалентно: step = step * 5
        step /= 2; // эквивалентно: step = step / 2
        String person = "ГГ";
        String monster = "Мм";
        String gamingField = "+ —— + —— + —— +\n"
                + "|    |    |    |\n"
                + "+ —— + —— + —— +\n"
                + "|    | " + monster + " |    |\n"
                + "+ —— + —— + —— +\n"
                + "| " + person + " |    |    |\n"
                + "+ —— + —— + —— +";
        String begin = "|    | |";
        String end = " |    |";
        String full = begin + monster + end; // |    | Мм |    |
        System.out.println("Привет! Ты готов начать игру? Напиши: ДА или НЕТ");
        System.out.println("Количество жизней: " + personLive);
        Scanner scanner = new Scanner(System.in);
        String answer = scanner.nextLine();
        personX = 1;
        personY = 3;
        System.out.println(personX > 10); //выведет false
        System.out.println(personY == 3); //выведет true
        answer.equals("ДА");
        if (answer.equals("ДА")) {
            System.out.println("Начинаем играть");
        } else {
            System.out.println("Почему ты не захотел со мной играть(");
            System.out.println("Приходи ещё!");

        }
    }
}
