package org.example;

public class Main {
    public static void main(String[] args) {
        StringBuilderAndUndo str = new StringBuilderAndUndo();
        str.append("абпервый");
        System.out.println(str);
        System.out.println(str.length());
        System.out.println(str.capacity());

        StringBuilderAndUndo str1 = new StringBuilderAndUndo("аавторой");
        str1.append(" - capacity увеличился");
        System.out.println(str1);
        System.out.println(str1.length());
        System.out.println(str1.capacity());

        StringBuilderAndUndo str2 = new StringBuilderAndUndo(10);
        str2.append("55555");
        str2.append("10101");
        str2.append("0");
        System.out.println(str2);
//        System.out.println(str2.length());
//        System.out.println(str2.capacity());

        str2.undo();
        System.out.println("1 " + str2);
        str2.undo();
        str2.append("2");
        System.out.println("2 " + str2);
        str2.undo();
        System.out.println("3 " + str2);
        str2.undo();
        System.out.println("4 " + str2);
        str2.undo();
        System.out.println("5 " + str2);
        str2.undo();
        System.out.println("6 " + str2);

        System.out.println();


        System.out.println();
        System.out.println(str.compareTo(str1));
    }
}