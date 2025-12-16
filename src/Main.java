public class Main {
    public static void main(String[] args) {
        //Задача_1
        System.out.println("Task_1");
        var dog = 8.0;
        var cat = 3.6;
        var paper = 763789;
        System.out.println("dog="+dog+"  cat="+cat+"  paper="+paper);

        //Задача_2
        //Используем данные предыдущей задачи
        System.out.println("Task_2");
        dog=dog+4;
        cat=cat+4;
        paper=paper+4;
        System.out.println("dog="+dog+"  cat="+cat+"  paper="+paper);

        //Задача_3
        //Используем данные из предыдущей задачи
        System.out.println("Task_3");
        System.out.printf("dog="+(dog-3.5));
        System.out.printf("  cat="+(cat-1.6));
        System.out.println("  paper="+(paper-7639));

        //Задача_4
        System.out.println("Task_4");
        var friend=19;
        System.out.println(friend);
        friend=friend+2;
        System.out.println(friend);
        friend=friend/7;
        System.out.println(friend);

        //Задача_5
        System.out.println("Task_5");
        var frog=3.5;
        System.out.println(frog);
        frog=frog*10;
        System.out.println(frog);
        frog=frog/3.5;
        System.out.println(frog);
        frog=frog+4;
        System.out.println(frog);

        //Задача_6
        System.out.println("Task_6");
        var firstFighter=78.2;
        var secondFighter=82.7;
        System.out.println("Общая масса бойцов= "+(firstFighter+secondFighter)+" кг");
        System.out.println("Разница в весе бойцов= "+(secondFighter-firstFighter)+" кг");

        //Задача_7
        //Используются данные из предыдущей задачи
        System.out.println("Task_7");
        System.out.println("Остаток от деления= "+(secondFighter%firstFighter)+" кг");

        //Задача_8
        System.out.println("Task_8");
        var fullTime=640;
        var normTime=8;
        var loosers=fullTime/normTime;
        System.out.println("Всего работников в компании- "+loosers+" человек.");
        loosers=loosers+94;
        fullTime=loosers*normTime;
        System.out.println("Если в компании работает "+loosers+" человек, то всего "+fullTime+" часов работы может быть поделено между сотрудниками.");
    }
}

