import java.util.Scanner;
public class PE04_CasconFernando {
    static Scanner sc = new Scanner(System.in);
    static String optionsVar = "";

    public static void main(String[] args) {

        do {
            optionsVar = options();
            switch (optionsVar.toLowerCase()) {
                case "a":
            }

        } while (!optionsVar.equalsIgnoreCase("d"));

        sc.close();
    }

    public static String options() {
        System.out.println("Lights control:");
        System.out.println("a. Control a room. ");
        System.out.println("b. Control all the rooms. ");
        System.out.println("c. Show the real state of the lights. ");
        System.out.println("d. Exit. ");
        return sc.nextLine();
    }

}
