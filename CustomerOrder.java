import java.util.Scanner;


public class CustomerOrder {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        login(scan);
        int age = customerInfo(scan);
        customerOrder(scan, age);


        myText("Thanks for shopping with us");
    }
          public static void myText(String message) {
              System.out.println(message);

        }
        public static void login(Scanner scan) {
            String username = "cjgwapo";
            String password = "friza123";
            String user, pass;

            while (true) {
                myText("Welcome to the Login Form");
                System.out.println("Enter your username:");
                user = scan.nextLine();
                System.out.println("Enter your password:");
                pass = scan.nextLine();
                if (user.equals(username) && pass.equals(password)) {
                    myText("you are successfully logged in");
                    break;
                } else {
                    myText("Invalid username or password. Please try again.");
                }
            }
        }
        public static int customerInfo(Scanner scan) {
            myText("Welcome to the Customer Form");
            System.out.println("Enter customer name :");
            String name = scan.nextLine();
            System.out.println("Enter customer Age :");
            int age = scan.nextInt();
            myText("Customer Name : " + name + " The age of the customer is " + age);

            return age;

           }
           public static void customerOrder(Scanner scan, int age) {
        myText("Welcome, to the Order Form ");
               System.out.println("What's your order? ");
               scan.nextLine();
               String order = scan.nextLine();

               System.out.println("Price of your order? ");
               int price = scan.nextInt();

               System.out.println("How many would you like to buy? ");
               int qty = scan.nextInt();

               int age1;

               if (age >= 60 ) {
                   System.out.println("your discount is 50%");
                   age1 = 50;
               } else {
                   System.out.println("your discount is 20%");
                   age1 = 20;
               }



                   double total, discount, tDiscount, finalPrice;
                   total = price * qty;
                   discount = (double) age1 / 100;
                   tDiscount = total * discount;
                   finalPrice = total - tDiscount;
                   myText("You ordered " + order + " The quantity is " + qty + " And the total price is "
                           + total + " with discount " + age1
                           + "%" + " So your total is " + finalPrice );

       }


    }







