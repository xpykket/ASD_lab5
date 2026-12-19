import java.util.Scanner;

public class Main {
    private static long readPhoneNumber(Scanner scanner) {
        System.out.print("Введите номер телефона: ");
        return Long.parseLong(scanner.nextLine().trim());
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        PhoneHashTable table = new PhoneHashTable(5, 0.75);
        boolean running = true;

        while (running) {
            System.out.println("\n=== Хеш-таблица телефонных номеров ===");
            System.out.println("1. Найти номер");
            System.out.println("2. Добавить номер");
            System.out.println("3. Удалить номер");
            System.out.println("4. Напечатать таблицу");
            System.out.println("5. Выход");
            System.out.print("Выберите действие: ");

            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":
                    long searchKey = readPhoneNumber(scanner);
                    if (table.contains(searchKey)) {
                        System.out.println("Номер найден.");
                    } else {
                        System.out.println("Номер не найден.");
                    }
                    break;
                case "2":
                    long newKey = readPhoneNumber(scanner);
                    if (table.insert(newKey)) {
                        System.out.println("Номер добавлен.");
                    } else {
                        System.out.println("Такой номер уже есть в таблице.");
                    }
                    break;
                case "3":
                    long removeKey = readPhoneNumber(scanner);
                    if (table.remove(removeKey)) {
                        System.out.println("Номер удалён.");
                    } else {
                        System.out.println("Такого номера в таблице нет.");
                    }
                    break;
                case "4":
                    table.printTable();
                    break;
                case "5":
                    running = false;
                    System.out.println("Работа программы завершена.");
                    break;
            }
        }

        scanner.close();
    }
}
