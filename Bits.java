import java.util.*;

public class Bits {
    public static void main(String[] args) {
        // int n = 5; //0101
        // int pos = 1;
        // int bitMask = 1 << pos;

        // int newNumber = bitMask | n;
        // System.out.println(newNumber);


        // int n = 5; //0101
        // int pos = 2;
        // int bitMask = 1 << pos;
        // int notBitMask = ~(bitMask);

        // int newNumber = notBitMask & n;
        // System.out.println(newNumber);


        Scanner sc = new Scanner(System.in); 
        int operation = sc.nextInt();
        //operation=1 : set ->0101 ->0111 ->dec 7
        //operation=0 : clear
        int n = 5; //0101 
        int pos = 1;
        int bitMask = 1<<pos;
        if(operation == 1) {
       
            int newNumber = bitMask | n;
            System.out.println(newNumber);
        }else{
            int newBitMask = ~(bitMask);
            int newNumber = newBitMask & n;
            System.out.println(newNumber);
        }

    }
}
