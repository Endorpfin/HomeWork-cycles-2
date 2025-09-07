//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("     Задача 1 ");
        //#1
        int salary = 15000;
        int total = 0;
        int i = 0;
        while (total <= 2_459_000) {
            i++;
            total = total + salary;
            System.out.println("Месяц " + i + " Сумма накоплений = " + total);
        }
        System.out.println(i + " месяцев необходимо, что бы накопить " + total);

        System.out.println("     Задача 2 ");
        //#2
        int i1 = 0;
        while (i1 <= 10) {
            System.out.print(i1 + " ");
            i1++;
        }
        System.out.println();
        for (int i2 = 10; i2 >= 1; i2--) {
            System.out.print(i2 + " ");
        }

        System.out.println();
        System.out.println("     Задача 3 ");
        //#3
        int y = 12_000_000;
        int year = 1;
        for (; year <= 10; year++) {
            int birthRate = (y / 1000) * 17; //204 000 рождаемость
            int mortality = (y / 1000) * 8; //96 000 смертность
            int increase = birthRate - mortality;//108 000 прирост
            y = y + increase;

            System.out.println("Год " + year + " численность населения составляет " + y);
        }

        System.out.println("     Задача 4 ");
        //#4
        int achmentstta = 15000;
        int total1 = 0;
        int month = 0;
        while (total1 <= 12_000_000) {
            total1 = total1 + (total1 / 100) * 7;
            total1 = total1 + achmentstta;
            month++;
            System.out.println("Месяц " + month + " Сумма накоплений = " + total1);
        }
        System.out.println(month + " месяцев необходимо, что бы накопить " + total1);

        System.out.println("     Задача 5 ");
        //#5
        int achmentstta1 = 15000;
        int total2 = 0;
        int month1 = 0;
        while (total2 <= 12_000_000) {
            total2 = total2 + (total2 / 100) * 7;
            total2 = total2 + achmentstta1;
            month1++;
            if (month1 % 6 == 0) {
                System.out.println("Месяц " + month1 + " Сумма накоплений = " + total2);
            }
        }

        System.out.println("     Задача 6 ");
        //#6
        int achmentstta2 = 15000;
        int total3 = 0;
        int month2 = 1;
        while (month2 <= 108) {
            total3 = total3 + (total3 / 100) * 7;
            total3 = total3 + achmentstta2;
            if (month2 % 6 == 0) {
                System.out.println("Месяц " + month2 + " Сумма накоплений = " + total3);
            }
            month2++;
        }

        System.out.println("     Задача 7 ");
        //#7
        int friday = 5;
        while (friday <= 31) {
            System.out.println("Сегодня пятница, " + friday + "-е число. Необходимо подготовить отчет");
            friday += 7;
        }

        System.out.println("     Задача 8 ");
        //#8
        int years = 2025;
        int periodComet = 79;
        int startYears = years - 200;
        int endYears = years + 100;
        for (years = 0; years <= endYears; years++) {
            if (years % periodComet == 0 && years >= startYears) {
                System.out.println(years);
            }
        }


    }
}