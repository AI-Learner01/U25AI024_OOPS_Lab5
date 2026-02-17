import java.util.Scanner;
class Product 
{
        int ProductID;
        String Name;
        int CategoryID;
        double UnitPrice;
}

public class ElectricalProduct extends Product
{
    float VoltageRange; 
    float Wattage;

    public ElectricalProduct(){}
    public ElectricalProduct(int pid,String name,int cid,double price,float vr,float watt)
    {
        this.ProductID=pid;
        this.Name=name;
        this.CategoryID=cid;
        this.UnitPrice=price;
        this.VoltageRange=vr;
        this.Wattage=watt;
    }

    void Change(float watt,double price)
    {
        this.Wattage=watt;
        this.UnitPrice=price;
    }

    public void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter Product ID : ");
        int pid=sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Name : ");
        String name=sc.nextLine();
        System.out.println("Enter Category ID : ");
        int cid=sc.nextInt();
        System.out.println("Enter Unit Price : ");
        double price=sc.nextDouble();
        System.out.println("Enter Voltage Range : ");
        float vr=sc.nextFloat();
        System.out.println("Enter Wattage : ");
        float watt=sc.nextFloat();
        ElectricalProduct pr=new ElectricalProduct(pid,name,cid,price,vr,watt);

        System.out.println("Enter change Wattage : ");
        watt=sc.nextFloat();
        System.out.println("Enter change Unit Price : ");
        price=sc.nextDouble();
        pr.Change(watt,price);

        System.out.print("Product ID : "+pr.ProductID);
        System.out.print("Name : "+pr.Name);
        System.out.println("Category ID : "+pr.CategoryID);
        System.out.println("Unit Price : "+pr.UnitPrice);
        System.out.println("Voltage Range : "+pr.VoltageRange);
        System.out.println("Wattage : "+pr.Wattage);
    }
}