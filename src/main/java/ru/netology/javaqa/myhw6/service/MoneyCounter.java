package ru.netology.javaqa.myhw6.service;

public class MoneyCounter {
    public int calculate(int income, int expenses, int threshold) {
        int money = 0;
        int restMonths = 0;

        for (int month = 1; month <= 12; month++) {
            System.out.print("Месяц " + month + ". Денег " + money + ". ");

            if (money >= threshold) {
                System.out.print("Буду отдыхать. ");
                // 1) обязательные траты
                money -= expenses;
                System.out.print("Потратил -" + expenses + ", ");
                // 2) траты на отдых: остаток уменьшается в три раза
                int before = money;
                // хотим получить такие же числа, как в примере (12000, 11334, 15778),
                // поэтому берём lost = before * 2 / 3 и остаток = before - lost
                int lost = before * 2 / 3;
                money = before - lost;
                System.out.println("затем ещё -" + lost);
                restMonths++;
            } else {
                System.out.print("Придётся работать. ");
                money += income;
                System.out.print("Заработал +" + income + ", ");
                money -= expenses;
                System.out.println("потратил -" + expenses);
            }
        }

        return restMonths;
    }


}
