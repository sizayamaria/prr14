import java.time.LocalDateTime;
import java.util.Scanner;

public class pr14 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        LocalDateTime[] dates = new LocalDateTime[50]; // масив дат з обмеженням в 50 записів
        String[] notes = new String[50]; // масив текстів записів

        int count = 0;

        while (true) {
            System.out.println("\n1 - Додати запис");
            System.out.println("2 - Видалити запис");
            System.out.println("3 - Переглянути всі записи");
            System.out.println("0 - Вихід");

            int choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == 0) break;

            switch (choice) {

                case 1:
                    if (count >= 50) {
                        System.out.println("Щоденник заповнений!");
                        break;
                    }

                    try {
                        System.out.println("Введіть дату (рік місяць день):");
                        int year = scanner.nextInt();
                        int month = scanner.nextInt();
                        int day = scanner.nextInt();
                        scanner.nextLine();

                        // створення дати без часу
                        LocalDateTime date = LocalDateTime.of(year, month, day, 0, 0);

                        System.out.println("Введіть текст запису:");
                        String text = scanner.nextLine();

                        dates[count] = date;
                        notes[count] = text;
                        count++; // збільшення кількості записів

                        System.out.println("Запис додано!");

                    } catch (Exception e) {
                        System.out.println("Некоректне введення!");
                        scanner.nextLine();
                    }
                    break;

                case 2:
                    try {
                        System.out.println("Введіть дату для видалення (рік місяць день):");
                        int year = scanner.nextInt();
                        int month = scanner.nextInt();
                        int day = scanner.nextInt();
                        scanner.nextLine();

                        LocalDateTime dateToDelete = LocalDateTime.of(year, month, day, 0, 0);

                        boolean found = false; // чи знайдено запис

                        for (int i = 0; i < count; i++) {
                            // правильне порівняння дат
                            if (dates[i].isEqual(dateToDelete)) {


                                for (int j = i; j < count - 1; j++) {
                                    dates[j] = dates[j + 1];
                                    notes[j] = notes[j + 1];
                                }

                                count--; // зменшення кількості записів
                                found = true;

                                System.out.println("Запис видалено!");
                                break;
                            }
                        }

                        if (!found) {
                            System.out.println("Запис не знайдено!");
                        }

                    } catch (Exception e) {
                        System.out.println("Некоректне введення!");
                        scanner.nextLine();
                    }
                    break;

                case 3:
                    if (count == 0) {
                        System.out.println("Записів немає.");
                    } else {
                        for (int i = 0; i < count; i++) {
                            System.out.println(dates[i] + " -> " + notes[i]);
                        }
                    }
                    break;

                default:
                    System.out.println("Невірний вибір!");
            }
        }

        scanner.close();
    }
}
