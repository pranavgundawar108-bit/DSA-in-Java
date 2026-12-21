//apna college:

//Q. Print number from 5 to 1:
// public class Recursion_DSA {
//     public static void printNumb(int n) {
//         if(n == 0) {
//             return;
//         }
//         System.out.println(n);
//         printNumb(n-1);
//     }

//     public static void main(String args[]) {
//         int n = 5;
//         printNumb(n);

//Q. Print number from 1 to 5:
// public class Recursion_DSA {
//     public static void printNumb(int n) {
//         if(n == 6) {
//             return;
//         }
//         System.out.println(n);
//         printNumb(n+1);
//     }

//     public static void main(String args[]) {
//         int n = 1;
//         printNumb(n);


//Q. Print sum of first n natural numbers:
// public class Recursion_DSA {
//     public static void printSum(int i,int n,int sum){
//         if(i==n){
//             sum +=i;
//             System.out.println(sum);
//             return;
//         }
//         sum += i;
//         printSum(i+1, n, sum);
    
//     }
//     public static void main(String[] args) {
//         printSum(1,5,0);

//Q. Print factorial of a number:
// public class Recursion_DSA {
//     public static int calcfactorial(int n){
//         if(n == 1 || n == 0){
//             return 1;
//         }
//         int fact_nm1 = calcfactorial(n-1);
//         int fact_n = n * fact_nm1;
//         return fact_n;

//     }
//     public static void main(String[] args) {
//         int n = 5;
//         int ans = calcfactorial(n);
//         System.out.println(ans);
        

//Q. Print the fibonacci series till nth term:
// public class Recursion_DSA {
//     public static void printfibonaccci(int a,int b,int n){
//         if(n == 0){
//             return;
//         }
//         int c = a + b;
//         System.out.println(c);
//         printfibonaccci(b, c, n-1);
//     }
//     public static void main(String[] args) {
//         int a = 0,b = 1;
//         System.out.println(a);
//         System.out.println(b);
//         int n = 7;
//         printfibonaccci(a, b, n-2);

//Q. Print x^n (stack height = n):
// public class Recursion_DSA {
//     public static int calculatepower(int x,int n){
//         if(n == 0){
//             return 1;
//         }
//         if(x == 0){
//             return 0;
//         }
//         int xPownm1 = calculatepower(x, n-1);
//         int xPown = x * xPownm1;
//         return xPown;
//     }
//     public static void main(String[] args) {
//         int x = 2,n = 5;
//         int ans = calculatepower(x,n);
//         System.out.println(ans);

//Q. Print x^n (stack height = log n):
// public class Recursion_DSA {
//     public static int calculatepower(int x,int n){
//         if(n == 0){
//             return 1;
//         }
//         if(x == 0){
//             return 0;
//         }
//         //n is even
//         if(n % 2 == 0){
//             return calculatepower(x, n/2) * calculatepower(x, n/2);

//         }
//         else{ //n is odd
//             return calculatepower(x, n/2) * calculatepower(x, n/2) * x;
//         }
//     }
//     public static void main(String[] args) {
//         int x = 2,n = 5;
//         int ans = calculatepower(x,n);
//         System.out.println(ans);


//Q. Tower Of Hanoi:
// public class Recursion_DSA {
////source-src
//     public static void towerOfHanoi(int n,String src,String helper,String dest){
//         if(n == 1){
//             System.out.println(" transfer disk "+n+" from "+src+" to "+dest);
//             return;
//         }
//         towerOfHanoi(n-1, src, dest, helper);
//         System.out.println(" transfer disk "+n+" from "+src+" to "+ dest);
//         towerOfHanoi(n-1, helper, src, dest);
        
//     }
//     public static void main(String[] args) {
//         int n = 3;
//         towerOfHanoi(n, "S", "H", "D");


//Q. Print the string in reverse:    
// public class Recursion_DSA{
//     public static void printRev(String str,int idx){
//         if(idx == 0){
//             System.out.print(str.charAt(idx));
//             return; 
//         }
//         System.out.print(str.charAt(idx));
//         printRev(str, idx-1);
//     }
//     public static void main(String[] args) {
//         String str = "abcd";
//         printRev(str, str.length()-1);

//Q. Find the first and last occurance of an element in string:
// public class Recursion_DSA{
//     public static int first = -1;
//     public static int last = -1;

//     public static void findOccurence(String str,int idx,char element){
//         if(idx == str.length()){
//             System.out.println(first);
//             System.err.println(last);
//             return;
//         }
//         char currChar = str.charAt(idx);
//         if(currChar == element){
//             if(first == -1){
//                 first = idx;
//             }else{
//                 last = idx;
//             }
//         }
//         findOccurence(str, idx+1, element);

//     }
//     public static void main(String[] args) {
//         String str = "abaabjdjnc";
//         findOccurence(str,0,'a');


//Check if an array is sorted(Strictly increasing):
// public class Recursion_DSA{

//     public static boolean isSorted(int arr[],int idx){
//         if(idx == arr.length-1){
//             return true;
//         }
//         if(arr[idx] < arr[idx+1]){
//             //array is sorted till now:
//             return isSorted(arr, idx+1);

//         }else{
//             return false;
//         }

//     }
//     public static void main(String[] args) {
//         int arr[] ={1,3,2};
//         System.out.println(isSorted(arr, 0));


//Move all x to the end of a string:
// public class Recursion_DSA {
//     public static void moveAllx(String str,int idx,int count,String newString){
        
//         if(idx == str.length()){
//             for(int i=0;i<count;i++){
//                 newString +='x';
//             }
//             System.out.println(newString);
//             return;

//         }
//         char currChar = str.charAt(idx);
//         if(currChar == 'x') {
//             count++;
//             moveAllx(str, idx+1, count, newString);
            
//         }
//         else{
//             newString += currChar; //new string = new string + curr character
//             moveAllx(str, idx+1, count, newString);
            
//         }
//     }
//     public static void main(String[] args) {
//         String str = "axbxdcx";
//         moveAllx(str, 0, 0, "");

//Q. Remove duplicates in the string:
// public class Recursion_DSA {
//     public static boolean[] map = new boolean[26];
//     public static void removeDuplicate(String str,int idx,String newString){

//         if(idx == str.length()){
//             System.out.println(newString);
//             return;
//         }
//         char currChar = str.charAt(idx);
//         if(map[currChar - 'a']){
//             removeDuplicate(str, idx+1,newString);

//         }
//         else{
//             newString += currChar;
//             map[currChar - 'a'] =true;
//             removeDuplicate(str,idx+1,newString);
//         }
        
//     }
//     public static void main(String[] args) {
//         String str = "abbccssrtsb";
//         removeDuplicate(str,0,"");
        
    
//Q.Print all subsequences of a string:
// public class Recursion_DSA {
//     public static void subsequences(String str,int idx,String newString){
//         if(idx ==str.length()){
//             System.err.println(newString);
//             return;
//         }
//         char currChar = str.charAt(idx);
//         //to be:
//         subsequences(str, idx+1, newString+currChar);
//         // or not to be:
//         subsequences(str, idx+1, newString);
//     }
//     public static void main(String[] args) {
//         String str = "abc";
//         subsequences(str, 0, "");


//Q.Print all uique subsequences of a string:
// import java.util.HashSet;
// public class Recursion_DSA {
//     public static void subsequences(String str,int idx,String newString,HashSet<String>set){
//         if(idx ==str.length()){
//             if(set.contains(newString)){
//                 return;
//             }else{
//                 System.out.println(newString);
//                 set.add(newString);
//                 return;
//             }
//         }
//         char currChar = str.charAt(idx);
//         //to be:
//         subsequences(str, idx+1, newString+currChar,set);
//         // or not to be:
//         subsequences(str, idx+1, newString,set);
//     }
//     public static void main(String[] args) {
//         String str = "aaa";
//         HashSet<String> set = new HashSet<>();
//         subsequences(str, 0, "",set);

//Q. Print keypad combinations:
import java.util.HashSet;
public class Recursion_DSA {
    public static String[] keypad = {".","abc","def","ghi","jkl","mno","pqrs","tu","vwx","yz"};
    public static void printComb(String str,int idx,String combination){//combination-instead of new string given a meaningful name
        if(idx == str.length()){
            System.out.println(combination);
            return;
        }
        
        char currChar = str.charAt(idx);
        String mapping = keypad[currChar - '0'];

        for(int i=0;i<mapping.length();i++){
            printComb(str, idx+1, combination+mapping.charAt(i));
        }
    }
    public static void main(String[] args) {
        String str = "23";
        printComb(str, 0, "");
    }
    

        
    
}