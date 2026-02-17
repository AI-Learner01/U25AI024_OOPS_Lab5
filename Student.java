import java.util.Scanner;

public class Student {
    public static String Average(int m1, int m2, int m3) 
    {
        double avg = (m1+m2+m3)/3.0;
        if (avg>50) 
        {
            return "Pass";
        } 
        else 
        {
            return "Fail";
        }
    }

    public static String inputname(String name) 
    {
        return name;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String name = sc.nextLine();
        int m1 = sc.nextInt();
        int m2 = sc.nextInt();
        int m3 = sc.nextInt();
        System.out.println(inputname(name));
        System.out.println(Average(m1, m2, m3));
    }
}
