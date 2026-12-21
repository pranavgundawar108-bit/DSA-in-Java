//By Apna College


import java.util.*;
public class Stringbuilder {
    public static void main(String[] args) {
        // StringBuilder sb = new StringBuilder("Tony");
        // System.out.println(sb);

        // //char at index 0:
        // System.out.println(sb.charAt(0));
        
        // //set char at index 0:
        // sb.setCharAt(0,'P');
        // System.out.println(sb);

        // //Insert char at index 2:
        // sb.insert(2, 'n');
        // System.out.println(sb);

        // //delete the extra n:
        // sb.delete(2,3);
        // System.out.println(sb);
 
        StringBuilder sb = new StringBuilder("Hello");

        for(int i=0;i<sb.length()/2;i++) {
            int front = i;
            int back = sb.length() - 1 - i;

            char frontChar = sb.charAt(front);
            char backChar = sb.charAt(back);
            
            sb.setCharAt(front,backChar);
            sb.setCharAt(back,frontChar);


        }
        System.out.println(sb);


    }
}
