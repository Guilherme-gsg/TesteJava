import java.util.Scanner;

public class raizDeDelta {
    public static void main(String[] args)
    {
        Scanner scanner=new Scanner(System.in);

        double a= scanner.nextDouble();
        double b= scanner.nextDouble();
        double c= scanner.nextDouble();

        double delta = b*b - 4*a*c;

        if(delta<0) {
            double x1 = (-b + Math.sqrt(delta)) / (2 * a);
            double x2 = (-b - Math.sqrt(delta)) / (2 * a);
            System.out.printf("%.4f %.4f", x1, x2);

        } else if(delta == 0) {
            double x = -b / (2 * a);
            System.out.printf("%.4f", x);
        } else {
            System.out.println("nao ha raiz real");
        }
        scanner.close();

        }
}