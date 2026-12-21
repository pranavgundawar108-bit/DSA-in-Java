public class Adv_Patterns_DSA {
    public static void main(String[] args) {
        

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

    

