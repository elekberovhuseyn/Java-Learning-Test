package com.huseynelekber.lib;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

public class Murad {
    public static void main(String[] args) {
        String[] myStringarray =new String[3];

        myStringarray[0] = "A";
        myStringarray[1] = "B";
        myStringarray[2] = "C";

        System.out.println(myStringarray[0]);
        System.out.println(myStringarray[1]);
        System.out.println(myStringarray[2]);

        //ArrayList




        ArrayList<String> myMusicians = new ArrayList<String>();

        myMusicians.add("Eli");
        myMusicians.add("Elnur");
        myMusicians.add(1, "Huseyn");
        myMusicians.add("Mahir");






        System.out.println(myMusicians.get(0));
        System.out.println(myMusicians.get(1));
        System.out.println(myMusicians.get(2));
        System.out.println(myMusicians.get(3));


        //Set

        HashSet<String> mySet = new HashSet<>();
        mySet.add("Huseyn");
        mySet.add("Eli");
        mySet.add("Elnur");
        mySet.add("Huseyn");

        for (String item : mySet) {
            System.out.println(item);
        }

       //HashMap
        HashMap<String, String> myHashMap = new HashMap<>();
        myHashMap.put("name", "Huseyn");
        myHashMap.put("surname", "Elekberov");

        System.out.println(myHashMap.get("name") + " " + myHashMap.get("surname"));

        HashMap<String, Integer> myHashMap2 = new HashMap<>();
        myHashMap2.put("Huseyn", 20);
        System.out.println(myHashMap2.get("Huseyn"));
    }
   }


