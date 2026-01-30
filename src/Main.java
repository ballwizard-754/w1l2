import java.util.Scanner;

public class Main {
    public static void main(){
        //*Problem 1
        System.out.println("Semonov Semon Semonovic");
        System.out.println("123, That Street");
        System.out.println("State e Maduro");
        System.out.println("51-Venezuela");
        System.out.println("Venezula-The-ACtual");
        //*Problem 2
        String fname;
        System.out.print("Enter thee name:");
        Scanner name=new Scanner(System.in);
        fname=name.next();
        System.out.printf("Hello %s!",fname);
        //*Problem 3
        Double width=4.5;
        Double height=7.9;
        Double area=width*height;
        Double perimeter=2*(width+height);
        System.out.printf("The area is %.2f \n",area);
        System.out.printf("the perimeter is %s \n",perimeter);
        //*Problem 4
        Scanner input=new Scanner(System.in);
        System.out.print("Enter the radius of the cylinder: ");
        Double r=input.nextDouble();
        System.out.print("Enter the height of the cylinder: ");
        Double h=input.nextDouble();
        Double cyarea=2*3.14*r;
        Double volume=cyarea*h;
        System.out.printf("The area is %.2f\n",cyarea);
        System.out.printf("The volume is %.2f\n",volume);
        //*Problem 5

    }
}