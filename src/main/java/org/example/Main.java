package org.example;

import java.util.Scanner;

public class Main {
    public static int DayInYear (int year){
        if (year % 400 == 0) {
            //System.out.println("Количество дней 366");
            return 366;
        } else if (year % 100 == 0) {
            //System.out.println("Количество дней 365");
            return 365;
        } else {
            //System.out.println("Количество дней 366");
            if (year % 4 == 0){
                return 366;
            } else return 365;
        }
    }
    public static void main(String[] args) {
        int i = 0;
        while (true){
            System.out.println("Введите год:");
            Scanner scannerY = new Scanner(System.in);
            int year = scannerY.nextInt();
            System.out.println("Введите количество дней:");
            Scanner scannerD = new Scanner(System.in);
            int day = scannerD.nextInt();
            if (DayInYear(year)==day){
                i++;
            } else {
                System.out.println("Неправильно! В этом году "+DayInYear(year)+" дней!");
                break;
            }
        }
        System.out.println("Набрано очков: "+i);
    }
}