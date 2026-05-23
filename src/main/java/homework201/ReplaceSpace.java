package homework201;
import java.util.Scanner;

public class ReplaceSpace {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String stringInput;
        //Ввод строки с проверкой на допустимые символы
        while (true) {
            System.out.print("Введите строку: ");
            stringInput = scanner.nextLine();
            // Проверка длины
            if (stringInput.length() < 2) {
                System.out.println("Ошибка: строка должна иметь длину не менее 2 символов!");
                continue;
            }
            // Проверка на допустимые символы
            if (!isValidString(stringInput)) {
                System.out.println("Ошибка: недопустимые символы! Разрешены: буквы (A-Z a-z А-Я а-я), знаки (.,?!:;) и пробелы");
                continue;
            }
            break;
        }

        //Ввод символа для замены
        String searchString;
        while (true) {
            System.out.print("Введите символ для замены: ");
            searchString = scanner.nextLine();
            // Проверка: ровно один символ
            if (searchString.length() != 1) {
                System.out.println("Ошибка: нужно ввести один символ!");
                continue;
            }
            // Проверка: символ не должен быть пробелом
            if (searchString.equals(" ")) {
                System.out.println("Ошибка: пробел нельзя использовать в качестве символа для поиска!");
                continue;
            }
            // Проверка: символ должен быть допустимым
            if (!isValidString(searchString)) {
                System.out.println("Ошибка: символ для поиска должен быть буквой или знаком препинания!");
                continue;
            }
            break;
        }

        //Замена символа в строке
        String stringFixed = stringInput
                .replaceAll("\\s+", " ")
                .replace(searchString, " ")
                .replaceAll("\\s+", " ");

        //В задании явно указано вывести обе строки как один объект, так что объединил.
        String stringFull=stringInput+"\n" + stringFixed;
        System.out.println(stringFull);

        //Сравнить введенную строку с измененной
        if (stringInput.equals(stringFixed)) {
            System.out.println("Строка не изменилась");
        }
        scanner.close();
    }
    //Проверка строки и заменяемого символа (в виде строки) с помощью matches regex
    public static boolean isValidString(String stringInput) {
        return stringInput.matches("[A-Za-zА-Яа-яЁё.,?!:; ]+");
    }
}