package WEEK3;

public class KonversiSuhu {
  
    void celciusToFahrenheit(double celcius) {
        double fahrenheit = (celcius * 9/5) + 32;
        System.out.println(celcius + "°C = " + fahrenheit + "°F");
    }
    
    void celciusToReamur(double celcius) {
        double reamur = celcius * 4/5;
        System.out.println(celcius + "°C = " + reamur + "°R");
    }
}

