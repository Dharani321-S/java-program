//  import java.util.Scanner;
//  import java.util.Arrays;
// import java.util.HashMap;

 class Main { 
    public static void main(String[] args) {
                
                
        // Scanner sc = new Scanner(System.in);

        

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

                      

                      //day4


//1.menu calculation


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


//2. two sum(own problem)

       


//     
 

//3.2d array

        // int[][] matrix = {
        //     {1, 2, 3},
        //     {4, 5, 6},
        //     {7, 8, 9}
        // };
        // for (int i = 0; i < matrix.length; i++) {
        //     for (int j = 0; j < matrix[i].length; j++) {
        //         System.out.print(matrix[i][j] + " ");
        //     }
        //     System.out.println();
        // }


      //4. odd even program
      
//         Scanner sc = new Scanner(System.in);

//         System.out.print("Enter a number: ");
//         int num = sc.nextInt();
//         checkOddEven(num); 

//         sc.close();
//     }

    
//     public static void checkOddEven(int n) {
//         if (n % 2 == 0) {
//             System.out.println(n + " is an EVEN number.");
//         } else {
//             System.out.println(n + " is an ODD number.");
//         }
    
  



                                 //phase 2 of training

                                         //day 1


//1. single inheritance program

//         Developer d = new Developer();
//         d.work();
//         d.code();
//     }
// }

// class Employee {
//     void work() {
//         System.out.println("Employee is working");
//     }
// }

// class Developer extends Employee {
//     void code() {
//         System.out.println("Developer writes code");
//     }
//




                            //2. multilevel inheritance program


//  Puppy p = new Puppy();
//         p.eat();
//         p.bark();
//         p.play();
//     }
// }   
       

// class Animal {
//     void eat() {
//         System.out.println("Eating");
//     }
// }

// class Dog extends Animal {
//     void bark() {
//         System.out.println("Barking");
//     }
// }

// class Puppy extends Dog {
//     void play() {
//         System.out.println("Playing");



                            //3. hierarchical inheritance program




//         Developer d = new Developer();
//         d.assign();
//         d.work();

//         Professor p = new Professor();
//         p.teach();
//     }
// }

// class JobRole {
//     void assign() {
//         System.out.println("job is assigned");
//     }
// }

// class Developer extends JobRole {
//     void work() {
//         System.out.println("Developer Develops app");
//     }
// }

// class Professor extends JobRole {
//     void teach() {
//         System.out.println("Professor is teaching students");




                                     //4. super keyword program



//         Manager m = new Manager();
//         m.display();
//     }
// }

// class Employee {
//     int salary = 25000;
// }

// class Manager extends Employee {
//     int salary = 50000;

//     void display() {
//         System.out.println(super.salary);
//         System.out.println(salary);


                      //5.constructor  inheritance program
                    


//                       class Parent {
//     Parent() {
//         System.out.println("Parent Constructor");
//     }
// }

// class Child extends Parent {
//     Child() {
//         System.out.println("Child Constructor");
//     }
// }


//         Child c = new Child();



                                       //6.runtime polymorphism program



//   class Animal {
//     void sound() {
//         System.out.println("Animal Sound");
//     }
// }

// class Dog extends Animal {
//     void sound() {
//         System.out.println("Dog Barks");
//     }
// }


//         Dog d = new Dog();
//         d.sound();




                                        //7.compile time polymorphism program



// class Shape {
//     void area() {
//         System.out.println("Area Calculation");
//     }
// }

// class Circle extends Shape {
//     void area() {
//         double area = 3.14 * 5 * 5;
//         System.out.println(area);
//     }
// }

// class Rectangle extends Shape {
//     void area() {
//         int area = 5 * 4;
//         System.out.println(area);
//     }
// }


//         Shape s;

//         s = new Circle();
//         s.area();

//         s = new Rectangle();
//         s.area();


                             //8.simple program using inheritance


        


// class Shape {
//     protected String shapeName;
// public Shape(String shapeName) {
//         this.shapeName = shapeName;
//     }
// public Double calculateArea() {
//         return 0.0;
//     }
// public String getShapeName() {
//         return shapeName;
//     }
//     public void setShapeName(String shapeName) {
//         this.shapeName = shapeName;
//     }
// }

// class Square extends Shape {
//     private Integer side;
// public Square(Integer side) {
//         super("Square");
//         this.side = side;
//     }
// public Double calculateArea() {
//         return (double) (side * side);
//     }
// public Integer getSide() {
//         return side;
//     }
// public void setSide(Integer side) {
//         this.side = side;
//     }
// }

// class Rectangle extends Shape {
//     private Integer length;
//     private Integer breadth;
// public Rectangle(Integer length, Integer breadth) {
//         super("Rectangle");
//         this.length = length;
//         this.breadth = breadth;
//     }
// public Double calculateArea() {
//         return (double) (length * breadth);
//     }
// public Integer getLength() {
//         return length;
//     }
// public void setLength(Integer length) {
//         this.length = length;
//     }
// public Integer getBreadth() {
//         return breadth;
//     }
// public void setBreadth(Integer breadth) {
//         this.breadth = breadth;
//     }
// }

// class Circle extends Shape {
//     private Integer radius;
// public Circle(Integer radius) {
//         super("Circle");
//         this.radius = radius;
//     }
// public Double calculateArea() {
//         return Math.PI * radius * radius;
//     }
// public Integer getRadius() {
//         return radius;
//     }
// public void setRadius(Integer radius) {
//         this.radius = radius;
//     }
// }
//  System.out.println("1. Rectangle");
//         System.out.println("2. Square");
//         System.out.println("3. Circle");
//         System.out.println("Area Calculator --- Choose your shape");

//         int choice = sc.nextInt();

//         Shape shape = null;

//         if (choice == 1) {
//             System.out.println("Enter length and breadth:");
//             int length = sc.nextInt();
//             int breadth = sc.nextInt();
//             shape = new Rectangle(length, breadth);
//         } else if (choice == 2) {
//             System.out.println("Enter side:");
//             int side = sc.nextInt();
//             shape = new Square(side);
//         } else if (choice == 3) {
//             System.out.println("Enter Radius:");
//             int radius = sc.nextInt();
//             shape = new Circle(radius);
//         }

//         if (shape != null) {
//             System.out.printf("Area of %s is:%.2f%n", shape.getShapeName(), shape.calculateArea());
//         }

//         sc.close();




                                            //day 2



                //1.interface program

// interface payment{
//     void pay();
// }

// class upi implements payment{
//     public void pay(){
//         System.out.println("paying through upi");
//     }
// }


//         payment p = new upi();
//         p.pay();


                                          //2.interface program

//  dog d = new dog();
//         d.sound();
// }
// }
// interface animal{
//         void sound();
// }

// class dog implements animal{
//         public void sound(){
//             System.out.println("Dog barks");



                                 //3.own program using interface


// profession p = new profession();
//         p.work();
//     }
// }

// interface dharani{
//         void work();
// }
// class profession implements dharani{
//         public void work(){
//                 System.out.println("dharani is teaching");
                       

                    // 4.multiple inheritance program



//         C c = new C();
//         c.show();
//         c.display();
//     }
// }

// interface A {
//     void show();
// }
// interface B {
//     void display();
// }
// class C implements A, B {
//     public void show() {
//         System.out.println("Show  A");
//     }
//     public void display() {
//         System.out.println("Display B");


                        //5.abstraction program




//         Car c = new Car();
//         c.start();
//         c.stop();
//     }
// }
// abstract class vehicle {
//     abstract void start();
//     void stop() {
//         System.out.println("Vehicle stopped");
//     }
// }
// class Car extends vehicle {
//     void start() {
//         System.out.println("Car started");

                             

                        //6. own program using abstraction


// abstract class School {
//     abstract void happiness();
//     void sad(){
//         System.out.println("too much pressure");
//     }
// }

// class student extends School {
//     void happiness(){
//         System.out.println("school is fun");
//     }
// }

//         student s = new student();
//         s.happiness();
//         s.sad();


                                //7.own program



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
// public class CircleProperties {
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

                    //8.absstract class program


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
//         System.out.print("Enter radius: ");
//         double radius = sc.nextDouble();
//         Circle c = new CircleImpl(radius);
//         System.out.println("Radius: " + radius);
//         System.out.println("Diameter: " + c.getDiameter());
//         System.out.println("Area: " + c.getArea());

   

                                   //9. payment method using interface



// interface Payment {
//     void pay(double amount);
// }
// class UPI implements Payment {
//     public void pay(double amount) {
//         System.out.println("Paid " + amount + " using UPI");
//     }
// }
// class CreditCard implements Payment {
//     public void pay(double amount) {
//         System.out.println("Paid " + amount + " using Credit Card");
//     }
// }
//         Payment p1 = new UPI();
//         p1.pay(50);
//         Payment p2 = new CreditCard();
//         p2.pay(12000);



                              //10.vehicle program using abstraction


//  abstract class Vehicle {
//     abstract void start();
//     void stop() {
//         System.out.println("Vehicle stopped");
//     }
// }
// class Car extends Vehicle {
//     void start() {
//         System.out.println("Car is starting");
//     }
// }
//         Vehicle vehicle = new Car();
//         vehicle.start();
//         vehicle.stop();


                    //11. find thesecond largest element in an array


//         int[] arr = {12, 35, 1, 10, 34, 1};
//         System.out.println(secondLargest(arr));
//     }

//     public static int secondLargest(int[] arr) {
//         int first = Integer.MIN_VALUE, second = Integer.MIN_VALUE;
//         for (int num : arr) {
//             if (num > first) {
//                 second = first;
//                 first = num;
//             } else if (num > second && num != first) {
//                 second = num;
//             }
//         }
//         return second;




//         String original = "madam";
        
//         String reversed = new StringBuilder(original).reverse().toString();
        
//         if (original.equals(reversed)) {
//             System.out.println(original + " is a palindrome.");
//         } else {
//             System.out.println(original + " is not a palindrome.");
//         }
//     }
 


                                    // day 3


                                                       
                   // 1.exception handling program



   //a.arithmetic exception


// int a = 10;
// int b = 0;
// System.out.println(a / b);

     
    //b.null pointer exception


// String s = null;
// System.out.println(s.length());


    //c.array index out of bounds exception


// int[] arr = {1, 2, 3};
// System.out.println(arr[5]);


        //d.number format exception


// String str = "abc";
// int num = Integer.parseInt(str);



                         //2. exception handling using try catch block


// try {
//         int result = 10 / 0;
// }
// catch (ArithmeticException e) {
//         System.out.println("Cannot divide by zero");
// }
// System.out.println("Program continues...");



              // 3.finally block program




// try {
//         int result = 10 / 2;
// }
// catch (Exception e) {
//         System.out.println("exception");
// }
// finally {     
//            System.out.println("finally executed");
// }



                                      //4.throw keyword program


        // int age = 16;
        // if (age < 18) {
        //     throw new ArithmeticException("Age must be at least 18");
        // }
        // else {
        //     System.out.println("Age is valid");
        // }


                                  //5.program using throw keyword



        // System.out.print("Enter Age: ");
        // int age = sc.nextInt();
        
        // try {
        //     if(age < 18) {
        //         throw new Exception("Age must be 18 or above");
        //     }
        //     System.out.println("Eligible");
        // }
        // catch(Exception e) {
        //     System.out.println(e.getMessage());
        // }


                                 //day 4

                       // collection framework program


 
    }
}


       
        




 
