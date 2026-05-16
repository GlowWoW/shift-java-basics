package homework18;

public class Parrots38 {
    static void main(String[] args) {
        //Размер в различных единицах
        double boa=380;
        double parrot = 38;
        double monkey = 5;
        double elephant = 2;

        //Преобразование в метры
        boa=boa/100;
        parrot = boa/parrot;
        monkey = boa/monkey;
        elephant=boa/elephant;
        System.out.printf("%.2f%n%.2f%n%.2f%n%.2f%n%.2f%n",boa,parrot,monkey,elephant,boa+parrot+monkey+elephant);
    }
}
