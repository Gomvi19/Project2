//Suv class is a child of Vehicle and will override its custom methods as well as adding a new attribute called drivetrain
public class SUV extends Vehicle{
    public String driveTrain;

    //Constructor
    public SUV(String make, String model, int year, String driveTrain) {
        super(make, model, year);
        this.driveTrain = driveTrain;
    }

    //Setter and Getter
    public void setDriveTrain(String driveTrain) {

        this.driveTrain = driveTrain;
    }
    public String getDriveTrain() {

        return driveTrain;
    }

    //Overridden method will decrease fuel efficiency by 15% since SUV are bigger and heavier
    public void Efficiency(double miles, double gallons){
        double mpg = miles/gallons;
        // SUVs are usually less efficient due to weight and size
        mpg *= 0.85; // reduce efficiency by 15%
        System.out.printf("This %s's fuel efficiency is: %.2f miles to the gallon.%n", Model, mpg);
    }

    //Overridden method to include new attribute
    public void updateInfo(String make, String model, int year, String driveTrain) {
        this.Make = make;
        this.Model = model;
        this.Year = year;
        this.driveTrain = driveTrain;
        System.out.println(toString());
    }

    //toString
    public String toString() {

        return super.toString()+" drive train is: "+driveTrain;
    }
}
