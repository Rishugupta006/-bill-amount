import java.util.Scanner;
class Bill{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the amount of pen:");
        float p=sc.nextFloat();
        System.out.println("enter the amount of pencil:");
        float q=sc.nextFloat();
        System.out.println("enter the amount of eraser:");
        float r=sc.nextFloat();
        float total=(p+q+r);
        float gst=(total*18)/100;
        float totalbill=total+gst;
        System.out.println("total bil with gst :"+totalbill);
    }
}