                    //day3


                //1. reverse string


// import java.util.Scanner;

// public class ReverseString {
//     @SuppressWarnings("ConvertToTryWithResources")
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
        
//         System.out.println("Enter a string to reverse:");
//         String input = sc.nextLine();
        
//         String reversed = reverseString(input);
        
//         System.out.println("Original string: " + input);
//         System.out.println("Reversed string: " + reversed);
        
//         sc.close();
//     }
    
//     public static String reverseString(String str) {
//         return new StringBuilder(str).reverse().toString();
//     }
// }

                     //2. reverse number


// import java.util.Scanner;

// public class ReverseString {
//     public static void main(String[] args) {
//         try (Scanner sc = new Scanner(System.in)) {
//             System.out.print("Enter a number: ");
//             int number = sc.nextInt();
//             int reverse = 0;
            
//             while (number != 0) {
//                 int digit = number % 10;
//                 reverse = reverse * 10 + digit;
//                 number = number / 10;
//             }
            
//             System.out.println("Reversed number is: " + reverse);
//         }
//     }
// }
    
// import java.util.Scanner;

// class ReverseString {
//     public static void main(String[] args) {
//         Scanner sc= new Scanner(System.in);

//         System.out.print("Enter how many values: ");
//         int size = sc.nextInt();

//         float[] celsius = new float[size];

//         for (int i = 0; i < size; i++) {
//             System.out.print("Enter Celsius value " + (i + 1) + ": ");
//             celsius[i] = sc.nextFloat();
//         }

//         for (int i = 0; i < size; i++) {
//             float fahrenheit = (celsius[i] * 9.0f / 5.0f) + 32.0f;
//             System.out.println(celsius[i] + " C = " + fahrenheit + " F");
//         }

//         sc.close();
//     }
// }

