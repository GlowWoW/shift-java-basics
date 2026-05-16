//Trim не использую, по условию пробелы по краям строки не сказано убирать.
//Регулярные выражения тоже не использую, их не было в лекциях. Хотя хорошо подходили бы под условие задания
//Удаление пробелов считается преобразованием, поэтому сравнивается оригинальная введенная строка с окончательно преобразованной
package homework201;
import java.util.Scanner;

public class ReplaceSpace {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        StringBuilder sb = null;
        //Ввод строки с проверкой на допустимые символы
        while (true) {
            System.out.print("Введите строку: ");
            String input = scanner.nextLine();
            sb = new StringBuilder(input);
            // Проверка длины
            if (sb.length() < 2) {
                System.out.println("Ошибка: строка должна иметь длину не менее 2 символов!");
                continue;
            }
            // Проверка на допустимые символы
            if (!isValidString(sb)) {
                System.out.println("Ошибка: недопустимые символы! Разрешены: буквы (A-Z a-z А-Я а-я), знаки (.,?!:;) и пробелы");
                continue;
            }
            break;
        }

        //Ввод символа для замены
        char searchChar = ' ';
        while (true) {
            System.out.print("Введите символ для замены: ");
            String symbolInput = scanner.nextLine();
            // Проверка: ровно один символ
            if (symbolInput.length() != 1) {
                System.out.println("Ошибка: нужно ввести один символ!");
                continue;
            }
            searchChar = symbolInput.charAt(0);
            // Проверка: символ не должен быть пробелом
            if (searchChar == ' ') {
                System.out.println("Ошибка: пробел нельзя использовать в качестве символа для поиска!");
                continue;
            }
            // Проверка: символ должен быть допустимым
            if (!isValidChar(searchChar)) {
                System.out.println("Ошибка: символ для поиска должен быть буквой или знаком препинания!");
                continue;
            }
            break;
        }

        //Сохранить исходную строку
        String originalRawString = sb.toString();
        fixSpaces(sb);
        //Заменить символ на пробел
        replaceCharWithSpace(sb, searchChar);
        //Удалить лишние пробелы после замены указанного символа на пробел
        fixSpaces(sb);
        String finalResult = sb.toString();
        //Создать StringBuilder для вывода новой и измененной строки как единого объекта
        StringBuilder output = new StringBuilder();
        output.append(originalRawString)
                .append("\n").append(finalResult);
        System.out.println(output);
        //Сравнить введенную строку с измененной
        if (originalRawString.equals(finalResult)) {
            System.out.println("Строка не изменилась");
        }
        scanner.close();
    }

    //Проверка содержимого StringBuilder на валидность
    public static boolean isValidString(StringBuilder sb) {
        for (int i = 0; i < sb.length(); i++) {
            if (!isValidChar(sb.charAt(i))) {
                return false;
            }
        }
        return true;
    }
    //Проверка посимвольно на валидность
    public static boolean isValidChar(char c) {
        //Пробел
        if (c == ' ') return true;
        //Знаки препинания
        if (c == '.' || c == ',' || c == '?' || c == '!' || c == ':' || c == ';') return true;
        //Буква приведена к нижнему регистру
        char lower = Character.toLowerCase(c);
        // Латинские буквы
        if (lower >= 'a' && lower <= 'z') return true;
        // Русские буквы
        if (lower >= 'а' && lower <= 'я') return true;
        // Буква Ё
        if (lower == 'ё') return true;
        return false;
    }

    //Удалить подряд идущие пробелы
    public static void fixSpaces(StringBuilder sb) {
        if (sb == null || sb.length() == 0) return;
        int i = 0;
        while (i < sb.length() - 1) {
            if (sb.charAt(i) == ' ' && sb.charAt(i + 1) == ' ') {
                sb.deleteCharAt(i);
            } else {
                i++;
            }
        }
    }
    //Заменить указанный символ на пробел
    public static void replaceCharWithSpace(StringBuilder sb, char ch) {
        for (int i = 0; i < sb.length(); i++) {
            if (sb.charAt(i) == ch) {
                sb.setCharAt(i, ' ');
            }
        }
    }
}