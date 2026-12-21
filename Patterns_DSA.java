/*Pattern 1:Solid rectangle
            *****
            *****
            *****
            *****
 */
public class Patterns_DSA {
    public static void main(String[] args) {
        // for(int i=0;i<4;i++){
        //     for(int j=0;j<5;j++){
        //         System.out.print("*");
        //     }
        //     System.out.println();
        // }
    
/*Pattern 2:
            *****
            *   *
            *   *
            ***** 
*/
        // for(int i=1;i<=4;i++) {
        //     for(int j=1;j<=5;j++) {
        //         if(i==1 || j==1 || i==4 || j==5) {
        //             System.out.print("*");
        //         } else {
        //             System.out.print(" ");
        //         }
        //     }
        //     System.out.println();
        // }
/*Pattern 3:Half Pyramid
            *
            **
            ***
            ****   n=4 
 */     
        // int n =4;   //We can also remove n and can put 4 just like prevoius ex
        // for(int i=1;i<=n;i++) {
        //     for(int j=1;j<=i;j++) {
        //         System.out.print("*");
        //     }
        //     System.out.println();
        // }
        

/*Pattern 4:
            ****
            ***
            **
            *
*/
        //  for(int i=4;i>=1;i--) {
        //     for(int j=1;j<=i;j++) {
        //         System.out.print("*");
        //     }
        //     System.out.println();
        // }
        
      
/*Pattern 5:
            *
           **
          ***
         ****  n=4  
*/      
        // int n = 4;
        // //outer loop
        // for(int i=1;i<=n;i++) {
        //     //inner loop//for printing spaces:
        //     for(int j=1;j<=n-i;j++){
        //         System.out.print(" ");
        //     }
        //     //inner loop -> star print
        //     for(int j=1;j<=i;j++){
        //         System.out.print("*");
        //     }
        //     System.out.println();
        // }    

/*Pattern 6:
            1
            1 2
            1 2 3
            1 2 3 4
            1 2 3 4 5 
//I havent took n and directly took 5 beacuse there are 5 rows
*/
        // for(int i=1;i<=5;i++) {
        //     for(int j=1;j<=i;j++) {
        //         System.out.print(j+" ");
        //     }
        //     System.out.println();
        // }

/*Pattern 7:Inverted half pyramid with numbers
            1 2 3 4 5
            1 2 3 4
            1 2 3
            1 2
            1
  */
        // for(int i=5;i>=1;i--){
        //     for(int j=1;j<=i;j++) {
        //         System.out.print(j+" ");
        //     }
        //     System.out.println();
        // }

/*Pattern 8:Floyd's Triangle
            1
            2 3
            4 5 6
            7 8 9 10
            11 12 13 14 15
  */
        // int number = 1;
        // for(int i=1;i<=5;i++) {
        //     for(int j=1;j<=i;j++) {
        //         System.out.print(number + " ");
        //         number++;

        //     }
        //     System.out.println();
        // }
/*Pattern 9:0-1 Triangle
            1
            0 1
            1 0 1
            0 1 0 1
            1 0 1 0 1
 */     
        // for(int i=1;i<=5;i++) {
        //     for(int j=1;j<=i;j++) {
        //         int sum = i+j;
        //         if(sum % 2 == 0) {
        //             System.out.print("1");
        //         }else {
        //             System.out.print("0");
        //         }
        //     }
            
        //     System.out.println();

/*Pattern 10:Butterfly Pattern
            *      *
            **    **
            ***  ***
            ********
            ********
            ***  ***
            **    **
            *      *
 */     
        // int n = 4;
        // for(int i = 1;i<=n;i++) {
        //     //1st part
        //     for(int j = 1;j<=i;j++) {
        //         System.out.print("*");
        //     } 
        //     //for spaces
        //     int spaces = 2*(n-i);
        //     for(int j = 1;j<=spaces;j++){
        //         System.out.print(" ");
        //     }
        //     //2nd part
        //     for(int j=1;j<=i;j++) {
        //         System.out.print("*");
        //     }
        //     System.out.println();
        // }   
        // //lower half 
        // for(int i = n;i>=1;i--) {
        //     //1st part
        //     for(int j = 1;j<=i;j++) {
        //         System.out.print("*");
        //     } 
        //     //for spaces
        //     int spaces = 2*(n-i);
        //     for(int j = 1;j<=spaces;j++) {
        //         System.out.print(" ");
        //     }
        //     //2nd part
        //     for(int j=1;j<=i;j++) {
        //         System.out.print("*");
        //     }
        //     System.out.println();
        // }          
          
/*Pattern 11:
            *****
           *****
          *****
         *****
        *****
*/
        
//         int n = 5;
//         for(int i = 1;i<=n;i++) {
//             //spaces
//             for(int j=1;j<=n-i;j++) {
//                 System.out.print(" ");
//             }
//             //stars
//             for(int j=1;j<=5;j++) {
//                 System.out.print("*");
//             }
//             System.out.println();
            
//         }
/*Pattern 12:Number Pyramid
            1
           2 2
          3 3 3
         4 4 4 4
        5 5 5 5 5 
//  */
//         int n = 5;
//         for(int i =1;i<=n;i++) {
//             //spaces
//             for(int j=1;j<=n-i;j++) {
//                 System.out.print(" ");
//             }
//             for(int j=1;j<=i;j++) {
//                 System.out.print(i + " ");
//             }
//             System.out.println();
//         }

/*Pattern 13:Palindromic Pattern 
             1
           2 1 2
         3 2 1 2 3
       4 3 2 1 2 3 4
     5 4 3 2 1 2 3 4 5        
 */
        // int n = 5;
        // for(int i = 1;i<=n;i++) {
        //     //for spaces
        //     for(int j =1;j<=n-i;j++) {
        //         System.out.print(" ");
        //     }
        //     //1st half pattern
        //     for(int j=i;j>=1;j--) {
        //         System.out.print(j);
        //     }
        //     //2nd half pattern
        //     for(int j =2;j<=i;j++) {
        //         System.out.print(j);
        //     }
        //     System.out.println();
        // }

/*Pattern 14:Diamond Pattern
            *
           ***
          *****
         *******
          *****
           ***
            *
 */
        int n = 4;
        for(int i=1;i<=4;i++) {
            for(int j = 1;j<=n-i;j++) {
                System.out.print(" ");
            }
            for(int j=1;j<=2*i-1;j++) {
                System.out.print("*");
            }
            System.out.println();
        }
        for(int i=n;i>=1;i--) {
            for(int j = 1;j<=n-i;j++) {
                System.out.print(" ");
            }
            for(int j=1;j<=2*i-1;j++) {
                System.out.print("*");
            } 
            System.out.println();   
        }
        
    }
    
}
