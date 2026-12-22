import java.util.Scanner;

public class GalaxyBuilder {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("🌌 Welcome to Galaxy Builder!");

        System.out.print("Enter your star name: ");
        String starName = sc.nextLine();

        System.out.println("⭐ Star created successfully!");
        System.out.println("Star Name: " + starName);

        sc.close();
    }
}