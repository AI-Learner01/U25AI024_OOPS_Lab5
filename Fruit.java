import java.util.Scanner;
public class Fruit 
{
    String name;
    String type; 
    double price;
    public Fruit() {}
    public Fruit(String name,String type,double pr) {
        this.name=name;
        this.type=type;
        this.price=pr;
    }
    void DisplayFruit()
    {
        System.out.println("Fruit Name : "+name);
        System.out.println("Fruit Type : "+type);
        System.out.println("Fruit Price : "+price);
    }

    public static void main(String[] args)
    {
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter fruit name :");
        String name1=sc.nextLine();
        String name2 =sc.nextLine();
        System.out.println("Enter fruit type :");
        String type1 =sc.nextLine();
        String type2 =sc.nextLine();
        System.out.println("Enter fruit price :");
        double price1=sc.nextDouble();
        double price2=sc.nextDouble();
        Fruit f1 =new Fruit(name1,type1,price1);
        Fruit f2 =new Fruit(name2,type2,price2);
        f1.DisplayFruit();
        f2.DisplayFruit();
    }
}