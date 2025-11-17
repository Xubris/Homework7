public class Main {
    public static void main(String[] args) {
        //Задание№1
        int firstFriday=3;
        for (int day=1; day<=31; day++){
            if ((day-firstFriday)% 7==0){
                System.out.println("Сегодня пятница, "+day+ "-e число. Необходимо подготовить отчет.");
            }
        }
        //Задание№2.1
        int km=500;
        do {
            System.out.println("Держитесь! Осталось "+km+" метров.");
            km=km+500;
        }while (km<=42195);
        System.out.println("Молодец!");
        //Задание№2.2
        for (int m=500; m<=42195; m=m+500){
            System.out.println("Держись! Осталось "+m+" метров.");
        }
        //Задание№3.1
        int budget=1300;
        int currentDay=0;
        int remainingAmount=budget;
        int parkingRate=100;
        while (remainingAmount>=parkingRate){
            currentDay++;
            if (currentDay %5==0) {
                System.out.println("День "+currentDay+": бесплатно (осталось:"+remainingAmount+"р.)");
                continue;}
                remainingAmount-=parkingRate;
            System.out.println("День "+currentDay+": оплачено 100р (осталось:"+remainingAmount+"р.)");
        }
        //Задание№3.2
        int budgett=1300;
        int remainingAmountt=budgett;
        int parkingRatee=100;
        int currentDayy=0;
        for (int day=1; remainingAmountt>=parkingRatee; day++){
            if (day %5==0){
                System.out.println("День "+day+": бесплатно (осталось:"+remainingAmountt+"р.)");
                currentDayy=day;
                continue;}
            remainingAmountt-=parkingRatee;
            System.out.println("День "+day+": оплачено 100р (осталось:"+remainingAmountt+"р.)");
            currentDayy=day;
        }
        //Задание№4
        int month =0;
        int total=0;
        while (true){
            month++;
            total+=15000;
            if (month % 6 ==0){
                double interest= total*0.07;
                total+=interest;
            }
            System.out.println("Месяц:"+month+",Сумма:"+total);
            if (total>=12000000){
                break;
            }
        }
        System.out.println("Цель достигнута.");
        System.out.println("Потребовалось месяцев:"+month);
        System.out.println("Итоговая сумма:"+total);
        //Задание№5
        int charge=20;
        int minutes=0;
        int overheats=0;
        while (charge < 100 && overheats <=3){
            minutes++;
            if (minutes % 10 == 0){
                overheats++;
                System.out.println("Произошел перегрев! Пропуск зарядки на 2 минуты.");
                continue;
            }
            charge +=2;
            if (overheats > 3){
                break;
            }
        }
        System.out.println("Время зарядки составило" +minutes+" минут.");
        System.out.println("Финальный уровень заряда:"+charge+" %.");
        System.out.println("Колличество перегревов:"+overheats+".");
    }
}