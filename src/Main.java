public class Main {
    public static void main(String[] args) {


        System.out.println("\n\tTask 1\n");
        int firstFriday = 3;
        for (int monthDay = 1; monthDay <= 31; monthDay++) {
            if ((monthDay - firstFriday) % 7 == 0) {
                System.out.println("Сегодня пятница " + monthDay + "е число. Необходимо подготовить отчет");
            }
        }


        System.out.println("\n\tTask 2-1\n");
        int myDistance = 0;
        int fullDistance = 42195;
        for (; myDistance < fullDistance; myDistance += 500) {
            {
                System.out.println("Держитесь! Осталось " + (fullDistance - myDistance) + " метров");
            }
        }


        System.out.println("\n\ttask 2-2\n");
        int distance = 42195;
        myDistance = 0;
        do {
            System.out.println("Держитесь! Осталось " + (fullDistance - myDistance) + " метров");
            myDistance += 500;
        }
        while (myDistance < distance);


        System.out.println("\n\tTask 3-1\n");
        int day = 0;
        int total = 1000;
        int price = 100;
        while (total >= price) {
            day += 1;
            if (day % 5 == 0) {
                System.out.println("День " + day + ", бесплатная парковка");
                continue;
            }
            total -= price;
            System.out.println("День " + day + ", списано " + price + ", баланс " + total);
        }
        System.out.println("Деньги закончились");


        System.out.println("\n\tTask 3-2");
        day = 1;
        total = 1000;
        price = 100;
        for (; total >= price; day += 1) {
            if (day % 5 == 0) {
                System.out.println("День " + day + ", бесплатная парковка");
                continue;
            }
            total -= price;
            System.out.println("День " + day + ", списано " + price + ", баланс " + total);
        }
        System.out.println("Деньги закончились");

        System.out.println("\n\tTask 4");
        int month = 0;
        int deposit = 15000;
        total = 0;
        while (true) {
            month++;
            total = total + deposit;
            if (month % 6 == 0) {
                total += (total * 7) / 100;
            }
            System.out.println("Месяц " + month + ", сумма " + total);
            if (total > 12_000_000) {
                break;
            }
        }


        System.out.println("\n\tTask 5\n");
        int charge = 20;
        int minute = 0;
        int overheats = 0;
        while (charge < 100 && overheats <= 3) {
            minute++;
            if (overheats == 3) {
                System.out.println("Зарядка досрочно завершена, текущий заряд " + charge);
                break;
            }
            if (minute % 10 == 0) {
                overheats++;
                System.out.println("Перегрев. Пауза 2 минуты");
                minute += 2;
                continue;
            }
            charge += 2;

        }
        System.out.println("Время зарядки составило " + minute + " минуты, заряд составляет " + charge);
    }
}






