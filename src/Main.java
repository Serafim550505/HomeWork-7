//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.println(" Домашнее задание № 7 ");
        System.out.println(" Задача № 1 ");
        int firstFriday = 3;
        for (int day = 1; day <= 31; day++) {
            if ((day - firstFriday) % 7 == 0 && day >= firstFriday) {
                System.out.println("Сегодня пятница, " + day + "-е число. Необходимо подготовить отчет");
            }
        }
        System.out.println();
        System.out.println();


        System.out.println(" Задача № 2 ");
        int distance = 0;
        do {
            System.out.println("Держитесь! Осталось " + (42_195 - distance) + " метров");
            distance += 500;
        } while (distance < 42_195);
        System.out.println();
        System.out.println();


        System.out.println(" часть 2 ");
        for (int Distance = 0; Distance <= 42_195; Distance += 500){
            System.out.println(" Держись ! Ты пробежал(а)  " + (Distance )  + " метров ");
        }
        System.out.println();
        System.out.println();


            System.out.println(" Задача № 3 ");
        int money = 1000;
        int day = 1;

        while (money > 0) {

            if (day % 5 == 0) {
                day++;
                continue;
            }

            money -= 100;
            day++;
        }

        System.out.println("На парковку хватит на " + (day - 1) + " дней");
        money = 1000;
        day = 1;
        for (; money > 0; day++) {
            if (day % 5 == 0) {
                continue;
            }
            money -= 100;
        }
        System.out.println("На парковку хватит на " + (day - 1) + " дней");

        System.out.println();
        System.out.println();


        System.out.println(" Задача № 4 ");
        int month = 0;
        int total = 0;
        while (true) {
            month++;
            total += 15_000;
            if (month % 6 == 0) {
                total += total * 7 / 100;
            }
            System.out.println("Месяц " + month +
                    ", сумма накоплений равна " + total + " рублей");
            if (total >= 12_000_000) {
                break;
            }
        }
        System.out.println();
        System.out.println();


        System.out.println(" Задача № 5");
        int charge = 20;
        int minute = 0;
        int overheats = 0;
        while (charge < 100 && overheats <= 3) {
            minute++;
            if (minute % 10 == 0) {
                overheats++;
                System.out.println("Перегрев! Зарядка приостановлена.");
                minute += 2;
                if (overheats > 3) {
                    System.out.println("Зарядка прекращена. Текущий заряд: " + charge + "%");
                    break;
                }
                continue;
            }
            charge += 2;
            if (charge > 100) {
                charge = 100;
            }
            System.out.println("Минута " + minute + ". Заряд: " + charge + " % ");
        }
        System.out.println("Время зарядки составило " + minute + " минут");
        System.out.println();
        System.out.println();


    }
}