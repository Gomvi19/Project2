//Parent class Vehicle implements the methods created in the interface and overrides them and creates custom methods for the child classes to use
public class Vehicle implements Details {
    protected String Make;
    protected String Model;
    protected int Year;

    //Constructor
    public Vehicle(String make, String model, int year) {
        this.Make = make;
        this.Model = model;
        this.Year = year;
    }

    //Setters and Getter
    public String getMake() {
        return Make;
    }
    public void setMake(String make) {
        this.Make = make;
    }
    public String getModel() {
        return Model;
    }
    public void setModel(String model) {
        this.Model = model;
    }
    public int getYear() {
        return Year;
    }
    public void setYear(int year) {
        this.Year = year;
    }

    //Interface Methods
    //displays how the engine starts given user input
    public void startEngine(String method) {
        System.out.println("This " + Model + " starts by " + method);
    }
    //Gives interest rate based on whether the vehicle is new or used
    public void rate() {
        if (Year >= 2025)
            System.out.println("Interest rate of the vehicle is: 06.73%");
        else
            System.out.println("Interest rate of the vehicle is: 11.87%");
    }

    //Custom methods
    //determines fuel efficiency given miles driven and gallons used
    public void Efficiency(double miles, double gallons){
        double mpg = miles/gallons;
        System.out.printf("This %s's fuel efficiency is: %.2f miles to the gallon.%n", Model, mpg);
    }

    //this method will allow the user to modify all attributes of the object and then will call the overridden toString method
    public void updateInfo(String make, String model, int year) {
        this.Make = make;
        this.Model = model;
        this.Year = year;
        System.out.println(toString());
    }

    //To string

    public String toString() {

        return "this vehicle is a: " + Make + "/" + Model + "/" + Year;
    }
}
