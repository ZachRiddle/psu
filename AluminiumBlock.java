public class AluminiumBlock {
    //Problem Statement: Describe what we did in class
    
    public double temp; //this is a field
    public static double pricePerGram = 1.01;


    public String toString() {
        return("temperature: " + temp);
    }
    //toString is an existing method.
    //so we are defining what toString prints out as the code in the toString.
    //sense printing an object prints it as a string through toString.
    public void printMe() {
        System.out.println("temperature: " + temp);
    }
    //the print me method prints the temperature
    //it does not change what b1 prints
}
