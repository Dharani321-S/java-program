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

// public class ReverseString {
    
//     // 1. Static Method for 2 numbers
//     static void add(int a, int b) {
//         System.out.println("Sum of 2: " + (a + b));
//     }

//     // 2. Static Method for 3 numbers (Overloaded)
//     static void add(int a, int b, int c) {
//         System.out.println("Sum of 3: " + (a + b + c));
//     }

//     public static void main(String[] args) {
//         // Object create panna ama direct-ah method per-ah koopduroam
//         add(5, 10);          
//         add(5, 10, 15);      
//     }
// }




// public class ReverseString {
    
//     static int findSum(int n) {
//         if (n == 1) {
//             return 1;
//         }
//         else {
//             return n + findSum(n - 1);
//         }
//     }

//     public static void main(String[] args) {
//         int number = 5;
//         int result = findSum(number);
        
//         System.out.println("The sum of first " + number + " numbers is: " + result);
//     }
// }



// import java.util.Scanner;

// abstract class Circle {
//     double radius;

//     Circle(double radius) {
//         this.radius = radius;
//     }

//     abstract double getArea();
//     abstract double getDiameter();
// }

// class CircleImpl extends Circle {
//     CircleImpl(double radius) {
//         super(radius);
//     }

//     double getArea() {
//         return Math.PI * radius * radius;
//     }

//     double getDiameter() {
//         return 2 * radius;
//     }
// }

// public class ReverseString {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         System.out.print("Enter radius: ");
//         double radius = sc.nextDouble();

//         Circle c = new CircleImpl(radius);

//         System.out.println("Radius: " + radius);
//         System.out.println("Diameter: " + c.getDiameter());
//         System.out.println("Area: " + c.getArea());
//     }
// }
// class InvalidAgeException extends Exception {
//     InvalidAgeException(String message) {
//         super(message);
//     }
// }

// public class ReverseString {
//     static void validate(int age) throws InvalidAgeException {
//         if(age < 18) {
//             throw new InvalidAgeException("Not Eligible to Vote");
//         }
//         System.out.println("Eligible");
//     }

//     public static void main(String[] args) {
//         try {
//             validate(16);
//         }
//         catch(Exception e) {
//             System.out.println(e.getMessage());
//         }
//     }
// }

// class ReverseString {
//      public static void main(String[] args) {
//         String str = null;
//         try {
//             System.out.println(str.length());
//         }
//         catch(NullPointerException e) {
//             System.out.println("string is null");
//         }
//     }

// }


// public class ReverseString {
//     public static void main(String[] args) {
//         String str = "swiss";

//         for (int i = 0; i < str.length(); i++) {
//             char ch = str.charAt(i);

//             if (str.indexOf(ch) == str.lastIndexOf(ch)) {
//                 System.out.println("First non-repeating character: " + ch);
//                 break;
//             }
//         }
//     }
// }

                             //1. arraylist


// import java.util.ArrayList;
// public class ReverseString {
//     public static void main(String[] args){
//         ArrayList<String>list=new ArrayList<String>();
//         list.add("john");
//         list.add("david");
//         list.add("mary");
//         System.out.println(list);
//         System.out.println("First student: " + list.get(0));
//         System.out.println( list.remove(1));
//         System.out.println(list.remove(1));
        
//         list.add(1,"peter");
//         System.out.println(list);
//         System.out.println(list.size());

//         }
//     }
    
                               

                                   //2.linkedlist

    

// import java.util.LinkedList;
// class ReverseString{
//     public static void main(String[] args) {
//         LinkedList<String> list = new LinkedList<>();
//         list.add("dharani");
//         list.add("prema");
//         list.add("dharun");
//         list.addFirst("ji");
//         list.addLast("mini");
//         System.out.println(list);
//         System.out.println(list.removeLast());
//         System.out.println(list.getFirst());
//         System.out.println(list.size());
//         System.out.println(list.remove(3));
//         System.out.println(list);

        
//     }
// }



// import java.util.ArrayList;
// public class ReverseString{
//     public static void main(String[] args) {
//         ArrayList<Integer> file = new ArrayList<>();
//         int n = 3;
//         for(int i = 1;i <= n;i++){
//         file.add(i);}
//         int fact = 1;
//         for(int num: file){
//             fact = fact*num;

//         }
//         System.out.println(fact);


//     }
// }




// import java.util.HashSet;
// class ReverseString{
//     public static void main(String[] args) {
//         HashSet<String> gmail = new HashSet<>();
//         gmail.add("xyz@gamil.com");
//         gmail.add("abc@gmail.com");
//         gmail.add("dharani@gmail.com");
//         gmail.add("abc@gmail.com");
//         gmail.add("prema@gmail.com");
//         System.out.println(gmail);
        
        
//     }
//}

// import java.util.Arrays;
// public class ReverseString{
//     public static void main(String[] args) {

//   int[] nums = {2, 6, 7, 4};
//         int target = 9;
//         System.out.println(Arrays.toString(solve(nums, target)));
//     }

//     public static int[] solve(int[] nums, int target) {
//         for (int i = 0; i < nums.length; i++) {
//             for (int j = i + 1; j < nums.length; j++) {
//                 if (nums[i] + nums[j] == target) {
//                     return new int[] {i, j};
//                 }
//             }
//         }
//         return new int[] {};
//     }
// }
    



                               //day 5

    
                  // file handling
 


                                      //1.methods of file




// import java.io.File;
// import java.io.IOException;
// public class ReverseString{
//     public static void main(String[] args)
//     throws IOException
//      {
//          File file = new File("student.txt");
//          file.createNewFile();
//          System.out.println("file created");
//          System.out.println(file.exists());
//          System.out.println(file.getName());
//          System.out.println(file.getAbsolutePath());
//          System.out.println(file.length());
//     }
// }

                           //2.filewriter

// import java.io.FileWriter;
// import java.io.IOException;
// public class ReverseString{
//     public static void main(String[] args) 
//      throws IOException{
//         FileWriter file =new FileWriter("student.txt");
//         file.write("if it belongs to you ,universe make it for you");
//         file.close();
//         System.out.println("written");
        
//     }
   
// }

                                    //3.filereader


// import java.io.FileReader;
// import java.io.IOException;
// public class ReverseString{
//     public static void main(String[] args) 
//      throws IOException{
//         FileReader file =new FileReader("student.txt");
//         int ch ;
//         while((ch = file.read())!=-1){
//         System.out.println((char)ch);
//         }
//         file.close();   
//     }
   
// }

                                  //4.bufferedwriter


// import java.io.BufferedWriter;
// import java.io.FileWriter;
// import java.io.IOException;
// public class ReverseString{
//     public static void main(String[] args) 
//      throws IOException{
//         BufferedWriter file =new BufferedWriter(new FileWriter("student.txt"));
//         file.write("if it belongs to you ,universe make it for you");
//         file.close();
//         System.out.println("written");
        
//     }
   
// }


                           //5.bufferedreader


// import java.io.BufferedReader;
// import java.io.FileReader;
// import java.io.IOException;
// public class ReverseString{
//     public static void main(String[] args) 
//      throws IOException{
//         BufferedReader file =new BufferedReader(new FileReader("student.txt"));
//         int ch ;
//         while((ch = file.read())!=-1){
//         System.out.println((char)ch);
//         }
//         file.close();   
//     }
   
// }





// import java.io.FileWriter;
// import java.io.IOException;
// public class ReverseString{
//     public static void main(String[] args)
//     throws IOException
//      {
//         FileWriter file = new FileWriter("college.txt");
//         file.write("click campus");

//         file.write ("bangaluru");
//         file.close();
//     }
//      }

// import java.io.File;
// import java.io.IOException;
// public class ReverseString{
//     public static void main(String[] args)
//     throws IOException
//      {
//         FileWriter file = new FileWriter("college.txt");
//         file.write("click campus");
        
//         file.write ("bangaluru");
//         file.close();
//     }
//      }



// import java.util.*;

// public class ReverseString {

//     public static void main(String[] args) {

//         int[] nums = {2, 6, 7, 4};
//         int target = 9;

//         System.out.println(Arrays.toString(solve(nums, target)));
//     }

//     public static int[] solve(int[] nums, int target) {

//         HashMap<Integer, Integer> map = new HashMap<>();

//         for (int i = 0; i < nums.length; i++) {

//             int diff = target - nums[i];

//             if (map.containsKey(diff)) {
//                 return new int[]{map.get(diff), i};
//             }

//             map.put(nums[i], i);
//         }

//         return new int[]{};
//     }
// }






// import java.util.*;
// class ReverseString{
//     public static void main(String[] args) {
//         int [] nums ={1,2,3,1};
//         System.out.println(containsduplicate(nums));
//     }
//     public static boolean containsduplicate  (int[]nums){
//         HashSet<Integer> set = new HashSet<>();
//         for(int num:nums){
//             if ( set.contains(num)){
//                 return true;
//             }
//             set.add(num);
//         }
//         return false;

//     }

// }
    



// import java.util.*;
// class ReverseString{
//     public static void main(String[] args) {
//         String s ="listen";
//         String t ="silent";
//         System.out.println(isAnagram(s,t));
//     }
//     public static boolean isAnagram(String s,String t ){
//         if((s.length()!=t.length()))
//         return false;

//         char[]a=s.toCharArray();
//         char[]b=t.toCharArray();

//         Arrays.sort(a);
//         Arrays.sort(b);

//         return true;

//     }
// }

                                  

                                   // day 6


                               // 1.thread program




// class MyThread extends Thread {
//     public void run() {
//         System.out.println("Thread running");
//     }
// }
// public class ReverseString {
//     public static void main(String[] args) {
//         MyThread t = new MyThread();
//         t.start();
//     }
// }


// class MyTask implements Runnable {
//     public void run() {
//         System.out.println("task executed");
//     }
// }
// public class ReverseString {
//     public static void main(String[] args) {
//         Thread t = new Thread(new MyTask());
//         t.start();
//     }
// }




// class demo extends Thread{
//     public void run(){
//         for ( int i=1;i<=5;i++){
//             System.out.println(i);
//             try{
//                 Thread.sleep(1000);
//             }
//             catch(Exception e){

//             }
//         }
//     }
// }
// class ReverseString{
//     public static void main(String[] args) {
//         Thread d = new demo();
//         d.start();
//     }
// }



// class Counter {
//     int count = 0;
//     synchronized void increment() {
//         count++;
//     }
// }
// class MyThread extends Thread {
//     Counter c;
//     MyThread(Counter c) {
//         this.c = c;
//     }
// public void run() {
//         for (int i = 1; i <= 1000; i++) {
//             c.increment();
//         }
//     }
// }
// class ReverseString {
//     public static void main(String[] args) throws Exception {
//         Counter c = new Counter();
//         MyThread t1 = new MyThread(c);
//         MyThread t2 = new MyThread(c);
//         t1.start();
//         t2.start();
//         t1.join();
//         t2.join();
//         System.out.println( c.count);
      
//     }
// }



// class NumberThread extends Thread{
//     public void run(){
//         for(int i=1;i<=10;i++){
//             System.out.println(i);
//             try{
//                 Thread.sleep(1000);
//             }
//             catch(Exception e){

//             }
//         }
//     }

// }
// public class ReverseString{
//     public static void main(String[] args) {
//         NumberThread t= new NumberThread();
//         t.start();
//     }
// }



// class EvenThread extends Thread {
//     public void run() {
//         for(int i = 2; i <= 10; i += 2) {
//             System.out.println("Even: " + i);
//         }
//     }
// }
// class OddThread extends Thread {
//     public void run() {
//         for(int i = 1; i <= 10; i += 2) {
//             System.out.println("Odd: " + i);
//         }
//     }
// }

// public class ReverseString {
//     public static void main(String[] args) {
//         EvenThread e = new EvenThread();
//         OddThread o = new OddThread();
        
//         e.start();
//         o.start();  
//     }
// }


// class Countdown extends Thread {
//     public void run() {
//         for(int i = 5; i >= 1; i--) {
//             System.out.println(i);
//         }
//     }
// }

// public class ReverseString {
//     public static void main(String[] args) {
//         Countdown c = new Countdown();
//         c.start();
//     }
// }




// class ThreadA extends Thread {
//     public void run() {
//         for(int i = 1; i <= 5; i++) {
//             System.out.println("Thread A: " + i);
//         }
//     }
// }

// class ThreadB extends Thread {
//     public void run() {
//         for(int i = 6; i <= 10; i++) {
//             System.out.println("Thread B: " + i);
//         }
//     }
// }

// public class ReverseString {
//     public static void main(String[] args) {
//         ThreadA a = new ThreadA();
//         ThreadB b = new ThreadB();
//         a.start();
//         b.start();
//     }
// }



// class ClicksTask implements Runnable {
//     public void run() {
//         for(int i = 1; i <= 10; i++) {
//             System.out.println("Clicks Campus");
//         }
//     }
// }

// public class ReverseString {
//     public static void main(String[] args) {
//         Thread t = new Thread(new ClicksTask());
//         t.start();
//     }
// }




// class Counter {
//     int count = 0;
//     synchronized void increment() {
//         count++;
//         System.out.println("Count: " + count);
//     }
// }

// class MyThread extends Thread {
//     Counter c;
//     MyThread(Counter c) {
//         this.c = c;
//     }
//     public void run() {
//         for(int i = 1; i <= 5; i++) {
//             c.increment();
//         }
//     }
// }

// public class ReverseString {
//     public static void main(String[] args) {
//         Counter c = new Counter();
//         MyThread t1 = new MyThread(c);
//         MyThread t2 = new MyThread(c);
//         t1.start();
//         t2.start();
//     }
// }



// public class ReverseString {
//     public static void main(String[] args) {

//         String str = "education";

//         int count = 0;

//         for(int i=0;i<str.length();i++){

//             char ch = str.charAt(i);

//             if(ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u'){
//                 count++;
//             }
//         }

//         System.out.println(count);
//     }
// }


// import java.util.*;

// public class ReverseString
// {
//     public static void main(String[] args)
//     {
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         String arr[] = new String[n];
//         for(int i = 0; i < n; i++)
//             arr[i] = sc.next();

//         int len = 0;
//         ArrayList<String> oddLength = new ArrayList<>();
//         for(int i = 0; i < n; i++)
//         {
//             len = arr[i].length();
//             if(len % 2 == 1)
//                 oddLength.add(arr[i]);
//         }

//         if(oddLength.size() == 0)
//             System.out.println("Better luck next time");
//         else
//         {
//             Iterator<String> itr = oddLength.iterator();
//             int max = -1;
//             String res = "";
//             while(itr.hasNext())
//             {
//                 String temp = itr.next();
//                 if(temp.length() > max)
//                 {
//                     res = temp;
//                     max = temp.length();
//                 }
//             }
//             System.out.println(res);
//         }
//     }}



// import java.util.*;

// public class ReverseString
// {
//     public static void main(String[] args)
//     {
//         Scanner sc = new Scanner(System.in);
//         Random rand = new Random();

//         int number = rand.nextInt(100) + 1;   
//         int guess;
//         int attempts = 0;

//         System.out.println("I'm thinking of a number between 1 and 100. Try to guess it!");

//         do
//         {
//             System.out.print("Enter your guess: ");
//             guess = sc.nextInt();
//             attempts++;

//             if(guess > number)
//                 System.out.println("Too High! Try again.");
//             else if(guess < number)
//                 System.out.println("Too Low! Try again.");
//             else
//                 System.out.println("Correct! You guessed it in " + attempts + " attempts.");

//         } while(guess != number);

//         sc.close();
//     }
// }



// import java.util.Scanner;

// public class ReverseString {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);

//         System.out.println("Pizza Categories");
//         System.out.println("1.Normal");
//         System.out.println("2.Delux");
//         System.out.print("Enter your Choice [1 or 2]: ");
//         int category = sc.nextInt();

//         System.out.println();
//         System.out.println("Pizza Types");
//         System.out.println("1.Veg");
//         System.out.println("2.Non Veg");
//         System.out.print("Enter your Choice [1 or 2]: ");
//         int ptype = sc.nextInt();

//         double basePrice;
//         if (category == 1 && ptype == 1) {
//             basePrice = 300.0;
//         } else if (category == 1 && ptype == 2) {
//             basePrice = 400.0;
//         } else if (category == 2 && ptype == 1) {
//             basePrice = 600.0;
//         } else if (category == 2 && ptype == 2) {
//             basePrice = 800.0;
//         } else {
//             System.out.println("Invalid Choice");
//             sc.close();
//             return;
//         }

//         System.out.println();
//         System.out.print("Enter Cheese? [1.Yes or 2.NO]: ");
//         int cheese = sc.nextInt();
//         double extraCheese = (cheese == 1) ? 100.0 : 0.0;

//         System.out.println();
//         System.out.print("Enter Topping? [1.Yes or 2.NO]: ");
//         int topping = sc.nextInt();
//         double extraTopping = (topping == 1) ? 100.0 : 0.0;

//         System.out.println();
//         System.out.print("Do you want Water Bottles? [1.Yes or 2.NO]: ");
//         int water = sc.nextInt();
//         double waterBottle = 0.0;
//         if (water == 1) {
//             System.out.print("How many bottles? : ");
//             int bottles = sc.nextInt();
//             waterBottle = 20.0 * bottles;
//         }

//         System.out.println();
//         System.out.print("Do you want Ketchup? [1.Yes or 2.NO]: ");
//         int ketchup = sc.nextInt();
//         double ketchupPackets = 0.0;
//         if (ketchup == 1) {
//             System.out.print("How many Packets? : ");
//             int packets = sc.nextInt();
//             ketchupPackets = 5.0 * packets;
//         }

//         System.out.println();
//         System.out.print("Do you want Soft Drinks? [1.Yes or 2.NO]: ");
//         int drinks = sc.nextInt();
//         double softDrinks = 0.0;
//         if (drinks == 1) {
//             System.out.print("How many Cans? : ");
//             int cans = sc.nextInt();
//             softDrinks = 75.0 * cans;
//         }

//         System.out.println();
//         System.out.print("Is it a Take Away? [1.Yes or 2.NO]: ");
//         int takeaway = sc.nextInt();
//         double takeAwayCharges = (takeaway == 1) ? 20.0 : 0.0;

//         double totalCost = basePrice + extraCheese + extraTopping + waterBottle
//                 + ketchupPackets + softDrinks + takeAwayCharges;
//         double gstCharges = totalCost * 0.18;
//         double netAmount = totalCost + gstCharges;

//         System.out.println();
//         System.out.println("** Pizza Bill Generator **");
//         System.out.println("-----------------------------");
//         System.out.println("Base Price\t= " + basePrice);
//         System.out.println("Extra Cheese\t= " + extraCheese);
//         System.out.println("Extra Toppings\t= " + extraTopping);
//         System.out.println("Water Bottle\t= " + waterBottle);
//         System.out.println("Ketchup Packets\t= " + ketchupPackets);
//         System.out.println("Soft Drinks\t= " + softDrinks);
//         System.out.println("Take Away Charges\t= " + takeAwayCharges);
//         System.out.println();
//         System.out.println("Total Cost\t= " + totalCost);
//         System.out.println("GST Charges\t= " + Math.round(gstCharges * 10.0) / 10.0);
//         System.out.println();
//         System.out.println("Net Amount Payable\t= " + Math.round(netAmount * 10.0) / 10.0);

//         sc.close();
//     }
// }




// public class ReverseString {
//     public static void main(String[] args) {
//         String str = "swiss";

//         for (int i = 0; i < str.length(); i++) {
//             char ch = str.charAt(i);

//             if (str.indexOf(ch) == str.lastIndexOf(ch)) {
//                 System.out.println("First non-repeating character: " + ch);
//                 break;
//             }
//         }
//     }
// }




public class ReverseString {
    public static void main(String[] args) {

        int n = 20;

        for (int i = 1; i <= n; i++) {

            if (i % 3 == 0 && i % 5 == 0) {
                System.out.println("FizzBuzz");
            } else if (i % 3 == 0) {
                System.out.println("Fizz");
            } else if (i % 5 == 0) {
                System.out.println("Buzz");
            } else {
                System.out.println(i);
            }
        }
    }
}