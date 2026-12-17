package com.huseynelekber.lib;

public class Loops {
      public static void main(String[] args) {
      int [] myNumbers = { 2,4,6,8,10,12,14,16};


      for ( int i = 0; i < myNumbers.length; i++) {
          int y = myNumbers[i] / 2;
          //   System.out.println(y);
      }
       for (int number : myNumbers){
          // System.out.println(number * 8 / 2);
       }
     //while
       int l = 0;
       while (l < 13){
           System.out.println("sikdir");
           l++;
       }
   }
}
