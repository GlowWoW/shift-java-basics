package homework18;

public class LogicalOperationTable {
    static void main(String[] args){
        System.out.println("P\t\tQ\t\tP AND Q\t\tP OR Q\t P XOR Q\tNOT P"); //Пришлось добавить больше табуляций, иначе таблица была неровная
        boolean p=false;  //Массивов в лекции не было
        boolean q=false;
        System.out.printf("%s\t%s\t%s\t\t%s\t %s\t\t%s\n",p,q, (p&&q), (p||q),(p^q), !p);
        p=!p;
        System.out.printf("%s\t%s\t%s\t\t%s\t %s\t\t%s\n",p,q, (p&&q), (p||q),(p^q), !p);
        p=!p;q=!q;
        System.out.printf("%s\t%s\t%s\t\t%s\t %s\t\t%s\n",p,q, (p&&q), (p||q),(p^q), !p);
        p=!p;
        System.out.printf("%s\t%s\t%s\t\t%s\t %s\t\t%s",p,q, (p&&q), (p||q),(p^q), !p);
    }
}
