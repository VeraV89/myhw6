import ru.netology.javaqa.myhw6.service.MoneyCounter;

public class Main {
    public static void main(String[] args) {
        MoneyCounter service = new MoneyCounter();

        int income = 10_000;
        int expenses = 3_000;
        int threshold = 20_000;

        int restMonths = service.calculate(income, expenses, threshold);

        System.out.println();
        System.out.println("Всего месяцев отдыха за год: " + restMonths);
    }


}
