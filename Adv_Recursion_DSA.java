//Q. Print all permutations of a string:
// public class Adv_Recursion_DSA {
//     public static void printPerm(String str,String permutation){
//         if(str.length()==0) {
//             System.out.println(permutation);
//             return;
//         }
        
        
//         for(int i = 0;i<str.length();i++){
//             char currChar = str.charAt(i);
//             //abc -> ab
//             String newStr = str.substring(0,i) + str.substring(i+1);
//             printPerm(newStr, permutation+currChar);
//         }
//     }
//     public static void main(String[] args) {
//         String str = "abc";
//         printPerm(str, "");
//     }
    
// }

//Q. Count total paths in amaze to move from(0,0)to(n,m):
// public class Adv_Recursion_DSA {
//     public static int countPaths(int i,int j,int n,int m){
        
//         if(i == n || j == m){
//             return 0;
//         }
        
//         if(i==n-1 && j==m-1){
//             return 1;
//         }
        
//         //move downwards
//         int downPaths = countPaths(i+1,j,n,m);
//         //move right
//         int rightPaths = countPaths(i, j+1, n, m);
//         return downPaths+rightPaths;
//     }
//     public static void main(String args[]){
//         int n=3,m=3;
//         int totalPaths=countPaths(0, 0, n, m);
//         System.out.println(totalPaths);


//     }
// }

//Q. Place tiles of size 1xm in a floor of size nxm:
// public class Adv_Recursion_DSA {
//     public static int placTiles(int n,int m){
//         if(n==m){
//             return 2;
//         }
//         if(n<m){
//             return 1;
//         }
        
        
//         //vertically placed:
//         int vertPlacements = placTiles(n-m, m);
//         //horizontally:
//         int horiPlacements = placTiles(n-1, m);
//         return vertPlacements+horiPlacements;
//     }
//     public static void main(String[] args) {
//         int n =3,m=3;
//         System.out.println(placTiles(n, m));
//     }
// }


//Q. Find the number of ways in which you can invite n people to your party,single or in pairs:
// public class Adv_Recursion_DSA {
//     public static int callGuests(int n){
//         if(n <= 1){
//             return 1;
//         }
        
//         //single:
//         int ways1 = callGuests(n-1);
//         //pair:
//         int ways2 = (n-1) * callGuests(n-2);

//         return ways1 + ways2;
//     }
//     public static void main(String[] args) {
//         int n = 4;
//         System.out.println(callGuests(n));
        
//     }
// }

//Q. Print all subsets of a set of first n natural numbers:
import java.util.*;
public class Adv_Recursion_DSA {
    public static void printSubset(ArrayList<Integer> subset){
        for(int i =-0;i<subset.size();i++){
            System.out.print(subset.get(i)+" ");
        }
        System.out.println();
    }
    public static void findSubsets(int n,ArrayList<Integer> subset){
        if(n == 0){
            printSubset(subset);
            return ;
        }
        
        //addd hoga:
        subset.add(n);
        findSubsets(n-1, subset);

        //add nahi hoga:
        subset.remove(subset.size()-1);
        findSubsets(n-1, subset);
    }
    public static void main(String[] args) {
        int n =3;
        ArrayList<Integer> subset = new ArrayList<>();
        findSubsets(n, subset);
        
    }
}