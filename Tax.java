import java.util.Scanner;
public class Tax {
    public static double CalcTax(double grossPay) 
    {
        return grossPay * 0.15;
    }

    public static double NetPay(double hours) 
    {
        double grossPay = hours * 12;
        return grossPay - CalcTax(grossPay);
    }

    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter no. of hours : ");
        double hours = sc.nextDouble();
        System.out.println(NetPay(hours));
    }
}
