import java.util.Scanner;

class BikeDemo {
    String bno;
    String name;
    int days;
    int charges;

    void input()
    // For get inputs
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter bike no :");
        bno = sc.nextLine();
        System.out.println("Enter name :");
        name = sc.nextLine();
        System.out.println("Enter days :");
        days = sc.nextInt();

    }

    void compute()
    // Following conditions
    {
        if (days <= 5) {
            charges = days * 500;
        } else if (days >= 5 && days <= 10) {
            charges = 2500+ 400* (days - 5);
        } else if (days >= 10 && days <= 12) {
            charges = 2500+2000+ 200 * (days-10);
        } else {
            System.out.println("That's Final ");
        }
    }

    void display()
    // For displaying data
    {
        System.out.print(" Bike no"+"\t"+"Name"+"\t"+"No of Days"+"\t"+"Charges");
        System.out.println(" ");
        System.out.print(bno + "\t\t");
        System.out.print(name + "\t");
        System.out.print(days + "\t\t");
        System.out.print(charges);

    }

    public static void main(String[] args) {
        BikeDemo m = new BikeDemo();// New object creation
        m.input();
        m.compute();
        m.display();
    }
}
