package com.huseynelekber.lib;

public class Statements {
    public static void main (String[] args) {
        int x = 5;
        x = x+1;
        System.out.println(x);
        x++;
        System.out.println(x);
        x--;
        System.out.println(x);
        x = x*5;
        System.out.println(x);
        x = x/5;
        System.out.println(x);
        int y = 10;
        System.out.println(x>y);
        System.out.println(y>x);

        //and = &&
        //or = ||
        //not = !
        int a = 5;
        int b = 10;
        int c = 15;
        System.out.println(a<b && b<c);
        System.out.println(a<b || b>c);
        System.out.println(!(a<b));


        //if statements
        if (a<b){
            System.out.println("a is less than b");

        }
        else if (a>b){
            System.out.println("a is greater than b");
        }
        else {
            System.out.println("a is equal to b");
        }
       int day = 1;
        String dayString = "";

        /*
        if (day == 1) {
            dayString = "Monday";}
            else if (day == 2) {
            dayString = "Tuesdey";}
            else if (day == 3) {
            dayString = "Wednesday";}
        else{
            dayString = "Sunday";
        }

            System.out.println(dayString);
       */

        //switch
        switch (day) {
            case 1:
                dayString = "Monday";
                break;
            case 2:
                dayString = "Tuesday";
                break;
            case 3:
                dayString = "Wednesday";
                break;
                default:
                dayString= "Sunday";
                    System.out.println(dayString);
        }


    }
 }
