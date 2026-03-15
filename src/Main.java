import java.sql.SQLOutput;
import java.util.Scanner;
import java.util.Random;

public class Main {

    static int record = 100;  // классовая переменная чтобы все методы могли ее использовать

    public static void main(String[] args) {
        luckyNumberGame();
        continueGame();
    }

    public static void luckyNumberGame() {
        Random random = new Random();  // задействуем модуль рандом
        int numRandom = random.nextInt(100) + 1;  // задаем переменную для рандомного числа и ее границы
        System.out.println("Программа создала рандомное число от 1 до 100, включительно, попробуйте его угадать!");
        Scanner num = new Scanner(System.in); // задаем ввод с клавиатуры
        System.out.println("Введите свое число");
        String userNum = num.nextLine();  // присваем переменной число введеное с консоли
        int count = 0;  // создание переменной для подсчета попыток

        while (true) {
            if (userNum.equalsIgnoreCase("result")) {  // задаю слово результат, чтобы при вводе выдавало скор
                System.out.println("Количество попыток - " + count + ". Лучший результат - " + record);

            } else if (numRandom > Integer.valueOf(userNum)) {  // условие 1
                System.out.println("Я сам в шоке, но загаданное число больше брат");
                count += 1;
            } else if (Integer.valueOf(userNum) > numRandom) { // условие 2
                System.out.println("Не ожидал от тебя такого. Заданное число меньше брат");
                count += 1;
            } else if (numRandom == Integer.valueOf(userNum)) { // условие конца игры
                System.out.println("Вы угадали, число - " + userNum + ". Количество ваших попыток - " + count);
                if (record > count) { // присваивание рекорда
                    record = count;
                }
                System.out.println("Ваш рекорд - " + record);
                break;
            }
            userNum = num.nextLine();
        }
    }

    public static void continueGame() {
        int totalGames = 1; // отсчет с 1 потому что всегда 1 игра сыграна
        Scanner strings = new Scanner(System.in); // хочет ли продолжить?
        while (true) {
            System.out.println("Хотели бы вы продолжить игру? (да/нет)");
            String answer = strings.nextLine();
            if (answer.equalsIgnoreCase("да")) {  // перезапуск игры по условию
                totalGames += 1;
                luckyNumberGame();
            } else {
                System.out.println("До скорых встреч, дружок");
                break;
            }
        }
        System.out.println("Вы сыграли - " + totalGames + " раз.");
        System.out.println("Ваш лучший счет - " + record);
    }
}



