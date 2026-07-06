//  import java.util.Scanner;
 class Main {
    public static void main(String[] args) {
        

         //  day 1
        // 1.program for primitive
        // int age = 21;
        // double salary = 25000.00;
        // boolean status = true;
        // System.out.println(age);
        // System.out.println( salary);
        // System.out.println( status);
        // 2.student profile
        // 
        // int studentAge = 20;
        // char studentGrade = 'A';
        // double studentGPA = 8.5;
        // boolean isEnrolled = true;
        // long studentID = 202612345L;
        // System.out.println("ID      : " + studentID);
        // System.out.println("Age     : " + studentAge);
        // System.out.println("Grade   : " + studentGrade);
        // System.out.println("GPA     : " + studentGPA);
        // System.out.println("Status  : " + (isEnrolled ? "Active" : "Inactive"));
        // 3.address details
        // System.out.println("name:dharani");
        // System.out.println("city:tamilnadu");
        // System.out.println("country:asia");
        // 4. swap variables
        // 
        // int a = 5,b = 10,temp;
        // temp = a;
        // a = b;
        // b = temp;
        // System.out.println(a+""+b);
        // 5.arithmatic calculation
        // int a = 2,b =4;
        // System.out.println("Addition = " + ( a + b));
        // System.out.println("Subtraction = " + ( a - b));
        // System.out.println("Multiplication = " + ( a * b));
        // System.out.println("Division = " + ( a / b));
        // 6. own program (my work)
        // int age = 22;
        // long mobileNumber = 9876543210L;
        // double marks = 85.50; 
        // char grade = 'A';
        // boolean isPass = true;
        // System.out.println("Age: " + age);
        // System.out.println("Mobile: " + mobileNumber);
        // System.out.println("Marks: " + marks);
        // System.out.println("Grade: " + grade);
        // System.out.println("Result: " + isPass);
        // 7. non primitive
        // String name = "thara";
        // int [] marks = { 78 , 98 ,77 };
        // System.out.println("Name =  " + name);
        // System.out.println("first mark = " + marks[1]);
        // System.out.println("Name Length: " + name.length());
        // System.out.println("Uppercase: " + name.toUpperCase());
        // day 2
        // 1.arithmatic operator program
        // int a = 10,b = 20;
        // int c = a + b;
        // int d = a - b;
        // int e = a * b;
        // int f = b / a;
        // int g = a % b;
        // System.out.println(c);
        // System.out.println(d);
        // System.out.println(e);
        // System.out.println(f);
        // System.out.println(g);
        //2. relational operator program
        // int userAge = 18;
        // int requiredAge = 18;
        // System.out.println(userAge > 18);
        // System.out.println(userAge >= requiredAge);
        // System.out.println(userAge < 18);
        // System.out.println(userAge == 18);
        // System.out.println(userAge != 20);
        // 3. logical operator program
        // int a = 10;
        // int b = 5;
        // // Condition: 'a' 5-vida perusa irukkanum AND 'b' 2-vida perusa irukkanum
        // if (a > 5 && b > 2) {
        //     System.out.println("Both conditions are True!");
        // } else {
        //     System.out.println("One or both conditions are False.");
        // }
        // 4.program exersise
        // int birthYear = 2004;
        // int birthMonth = 8;
        // int futureYear = 2030;   
        // int age = futureYear - birthYear;
        // int ageNotPassed = age - 1;
        // System.out.println("In the year " + futureYear + ":");
        // System.out.println("You will be either " + age + " or " + ageNotPassed + " years old.");
        // System.out.println("(Depending on whether your birth month " + birthMonth + " has arrived or not!)");
        // 5.next program
        // int age = 25;
        // int maxage = 30;
        // double AmountPerDay = 500.00;
        //6.conditional statement
        //odd or even program
        // int number = 10;
        // if (number % 2 == 0) {
        //     System.out.println(number + "  EVEN ");
        // } else {
        //     System.out.println(number + " ODD");
        //7.switch statement
        //  int day = 3;
        //     switch (day) {
        //         case 1 -> System.out.println("Monday");
        //         case 2 -> System.out.println("Tuesday");
        //         case 3 -> System.out.println("Wednesday");
        //         case 4 -> System.out.println("Thursday");
        //         case 5 -> System.out.println("Friday");
        //         case 6 -> System.out.println("Saturday");
        //         case 7 -> System.out.println("Sunday");
        //         default -> System.out.println("Invalid day number    }!");
        //     }
        // 8.loops
        // for (int i = 1; i <= 6; i++) {
        //     System.out.println("Iteration: " + i);
        // }
        //9. find the largest of three numbers
        //     int num1 = 25;
        //     int num2 = 42;
        //     int num3 = 18;
        //     int largest;
        //     if (num1 >= num2 && num1 >= num3) {
        //         largest = num1;
        //     } else if (num2 >= num1 && num2 >= num3) {
        //         largest = num2;
        //     } else {
        //         largest = num3;
        //     }
        //     System.out.println("Numbers: " + num1 + ", " + num2 + ", " + num3);
        //     System.out.println("Largest number: " + largest);
        // 10.prime numbers
        // int n = 11;
        // int count = 0;
        // for (int i = 1; i <= n; i++) {
        //     if (n % i == 0) {
        //         count++;
        //     }
        // }
        // if (count == 2) {
        //     System.out.println(n + " is a Prime Number.");
        // } else {
        //     System.out.println(n + " is not a Prime Number.");
        // }
        //11.sum the number  upto 1000
        // int n = 1000;
        // int total = (n * (n + 1)) / 2;
        // System.out.println(total);
        //    day 3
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
        //3. pattern program
        //  int n = 5;
        //     for (int i = n; i >= 1; i--) {
        //         for (int j = 1; j <= i; j++) {
        //             System.out.print("* ");
        //         }
        //         System.out.println();
        //     }
        // 4.array
        //  int[] arr = {10, 20, 30, 40, 50};
        //  int sum = 0;
        //  for (int i = 0; i < arr.length; i++) 
        //     {
        //         sum = sum +arr[i];
        //     }
        //     System.out.println(sum);
        //5. celsius to fahrenheit
//     import java.util.Scanner;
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
        //6. string methods
        // String str = "Hello";
        // int len = str.length();
        // System.out.println( len);
        // String upper = str.toUpperCase();
        // System.out.println( upper); 
        // String lower = str.toLowerCase();
        // System.out.println( lower); 
        // char ch = str.charAt(1);
        // System.out.println( ch);
        // int count = 0;
        // for (int i = 0; i < str.length(); i++) {
        //     char c = Character.toLowerCase(str.charAt(i));
        //     if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
        //         count++;
        //     }
        // }
        // System.out.println("Vowel count: " + count);
        //     int n = 5;
        //     System.out.println("Factorial of " + n + " = " + factorial(n));
        // }
        // public static int factorial(int n) {
        //     if (n == 0 || n == 1) {
        //         return 1;
        //     }
        //     return n * factorial(n - 1);



            //     Scanner sc = new Scanner(System.in)) {
            // System.out.println("1.Add 2.Sub 3.Mul 4.Div");
            // int choice = sc.nextInt();
            
            // int a = sc.nextInt();
            // int b = sc.nextInt();
            
            // switch (choice) {
            //     case 1 -> System.out.println(a + b);
            //     case 2 -> System.out.println(a - b);
            //     case 3 -> System.out.println(a * b);
            //     case 4 -> System.out.println(a / b);
            //     default -> System.out.println("Invalid");
        //     }
        // }
    

    }
}
    
