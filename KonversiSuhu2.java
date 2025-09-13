package WEEK3;

public class KonversiSuhu2  extends KonversiSuhu {
    void fahrenheitToReamur(double fahrenheit) {
        double celcius = (fahrenheit - 32) * 5/9;
        double reamur = celcius * 4/5;
        System.out.println(fahrenheit + "°F = " + reamur + "°R");
    }
}
