package homework19;
import java.util.Scanner;

public class MultiplicationTable {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int first = getValidInt(scanner, "Введите первое число: ", false);
        int second = getValidInt(scanner, "Введите второе число: ", false);
        int step = getValidInt(scanner, "Введите шаг: ", true);

        //Сортировка
        int start = Math.min(first, second);
        int end = Math.max(first, second);

        //Количество умножаемых значений (строк/столбцов)
        int count = (end - start) / step +1;
        if ((end - start) % step != 0) count++;

        //Создание массива значений
        int[] numbers = new int[count];
        //int id = 0;
        //for (int i = start; i <= end; i += step) numbers[id++] = i;
        //if (numbers[id - 1] != end) numbers[id] = end;
        for (int i = 0; i < count; i++) numbers[i] = start + i * step;
        if (numbers[count - 1]>end) numbers[count - 1]=end;

        printTable(numbers);
    }

    public static int getCellWidth(int number) { //Ширина поля результата умножения
        String data = String.valueOf(number);
        return data.length();
    }

    public static void printTable(int[] nums) { //Вывод таблицы
        int size = nums.length;
        // Максимальное по модулю число (на концах отсортированного массива)
        int maxAbs = Math.max(Math.abs(nums[0]), Math.abs(nums[size - 1]));
        // Ширина ячейки с запасом под знак минус и дополнительный отступ
        int maxWidth = getCellWidth(maxAbs * maxAbs)+2;

        // Заголовок
        System.out.printf("%" + maxWidth + "s", " ");
        for (int j = 0; j < size; j++) {
            System.out.printf("%" + maxWidth + "d", nums[j]);
        }
        System.out.println();

        // Таблица умножения
        for (int i = 0; i < size; i++) {
            System.out.printf("%" + maxWidth + "d", nums[i]);
            for (int j = 0; j < size; j++) {
                System.out.printf("%" + maxWidth + "d", nums[i] * nums[j]);
            }
            System.out.println();
        }
    }

    private static int getValidInt(Scanner scanner, String text, boolean positive) {
        while (true) {
            System.out.print(text);

            if (scanner.hasNextInt()) {
                int value = scanner.nextInt();
                if (positive && value <= 0) {
                    System.out.println("Ошибка: число должно быть положительным!");
                } else {
                    return value;
                }
            } else {
                System.out.println("Ошибка: введите целое число!");
                scanner.next();
            }
        }
    }
}
