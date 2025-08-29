//Victor Gomez, COP3330C, 08/28/2025
//This program creates objects of the child classes Sedan and SUV inserts them into an array of the parent class Vehicle
//and then prompts the user to perform all the overridden methods in the parent class and then prints the results after each method is completed
//user inputs all attributes of the class to modify or update the objects and also inputs information related to fuel economy for the program
//to calculate the fuel economy of the vehicle, also the program takes some of the attributes of the objects to display interest rates depending on the vehicle's age
import java.util.Scanner;

public class CarApp {
    public static void main(String[] args) {
        //variables to host user input
        String make,model,drivetrain,start;
        int year;
        boolean hybrid;
        Scanner scanner = new Scanner(System.in);
        //Instantiation of objects
        Vehicle car1 = new Sedan("Toyota","Corolla",2015,true);
        Vehicle car2 = new Sedan("Kia","Rio",2016,false);
        Vehicle car3 = new SUV("Ford","Explorer",2021,"AWD");
        Vehicle car4 = new  SUV("Toyota","Sequoia",2013,"AWD");
        Vehicle car5 = new  SUV("Nissan","Pathfinder",2018,"FWD");

        //objects are put into the array
        Vehicle[] dealer = {car1,car2,car3,car4,car5};
        //for loop goes through each object in the array performing all the methods of their classes
        for (int i = 0; i<dealer.length;i++) {
            System.out.println(dealer[i]);
            System.out.println("Enter miles driven: "); //User is asked for input
            double miles = scanner.nextDouble();
            System.out.println("Enter gallons used: "); //User is asked for input
            double gallons = scanner.nextDouble();
            dealer[i].Efficiency(miles,gallons); //call to method using user input as parameters
            System.out.println("Modify or update vehicle info");
            System.out.println("Enter or update make");
            make = scanner.next(); //User is asked for input
            System.out.println("Enter or update model");
            model = scanner.next(); //User is asked for input
            System.out.println("Enter or update year");
            year = scanner.nextInt(); //User is asked for input
            if (dealer[i] instanceof Sedan) { //updateInfo method has different parameters for each class so a verification must be made to see what attributes to ask the user for
                System.out.println("Is it a hybrid? (true/false)");
                hybrid = scanner.nextBoolean(); //User is asked for input
                ((Sedan)dealer[i]).updateInfo(make,model,year,hybrid); //call to method is made after typecasting the object
                dealer[i].Efficiency(miles,gallons); //new attributes change the initial output of this method so is run again to display any changes
            }
            else if (dealer[i] instanceof SUV) { //updateInfo method has different parameters for each class so a verification must be made to see what attributes to ask the user for
                System.out.println("Enter drive train");
                drivetrain = scanner.next(); //User is asked for input
                ((SUV)dealer[i]).updateInfo(make,model,year,drivetrain); //call to method is made after typecasting the object
                dealer[i].Efficiency(miles,gallons); //new attributes change the initial output of this method so is run again to display any changes
            }
            System.out.println("How does the engine start in this " + dealer[i].getModel() + "?"); //user is asked for input to run the instance methods
            start = scanner.next();
            dealer[i].startEngine(start); //call to method
            dealer[i].rate(); //call to method
            }
        }
}
