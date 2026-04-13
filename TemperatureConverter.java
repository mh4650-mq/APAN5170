import java.util.Scanner;
// We need do it part by part, firstly we do the celsius convert. 
public class TemperatureConverter {
    public static double convertCelsius(double celsius, String targetValue){
        if (targetValue.equalsIgnoreCase("F")){
            return (celsius * 9 / 5) + 32;
        } else if (targetValue.equalsIgnoreCase("K")){
            return celsius + 273.15;
        } else{
            System.out.println("The wrong unit");
            return 0;
        }
    }

// Now we need to prepare for the Fahrenheit convert.
    public static double convertFahrenheit(double fahrenheit, String targetValue){
        if (targetValue.equalsIgnoreCase("C")){
            return (fahrenheit - 32) * 5 / 9;
        } else if (targetValue.equalsIgnoreCase("K")) {
        double celsius = (fahrenheit - 32) * 5 / 9;
          return celsius + 273.15;
        } else {
        System.out.println("The wrong unit");
          return 0;
    }
} 

// Finally we do the Kelvin convert
    public static double convertKelvin( double kelvin, String targetValue){
        if (kelvin < 0){
            System.out.println("The value cannot be negative");
            return 0;
        }
        if (targetValue.equalsIgnoreCase("C")) {
            return kelvin - 273.15;
        } else if (targetValue.equalsIgnoreCase("F")){
            double celsius = kelvin - 273.15;
            return (celsius * 9 / 5) + 32;
        } else {
            System.out.println("The wrong unit");
            return 0;
        }
    }


//Now we need to create the main function
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
    //we need to input the number
        System.out.println("Please enter the temperature: ");
        double value = scanner.nextDouble();
    //we need to choose the unit like C,F,K
        System.out.println("Please enter the unit");
        String scale = scanner.next();
        if (scale.equalsIgnoreCase("C")){
        double ft = convertCelsius(value,"F");
        double kt = convertCelsius(value,"K");
        System.out.println(value + " °C equal " + ft + "°F and " + kt + "K");
        } else if (scale.equalsIgnoreCase("F")){
        double ct = convertFahrenheit(value, "C");
        double kt = convertFahrenheit(value, "K");
        System.out.println(value + "°F equal " + ct + "°C and " + kt + "K");
        } else if (scale.equalsIgnoreCase("K")){
            if (value < 0) {
                System.out.println("Invalid value");
        } else{
            double ct = convertKelvin(value, "C");
            double ft = convertKelvin(value, "F");
            System.out.println(value + "K equal " + ct + "°C and " + ft + "°F");
        }
        } else {
            System.out.println("Invalid unit");
    }
    scanner.close();
  }
}