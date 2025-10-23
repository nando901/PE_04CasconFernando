import java.util.Scanner;
public class PE04_CasconFernando {
    static Scanner sc = new Scanner(System.in);
    static String optionsVar = "";
    static int room = 0;
    static String roomName = "";
    static String lights = "";
    static String livingRoom = "", restroom = "", kitchen = "", room1 = "", room2 = "", room3 = "";
    static String allLights = "";

    public static void main(String[] args) {

        do {
            optionsVar = options();
            switch (optionsVar.toLowerCase()) {
                case "a":
                    controlRoom();
                break;
                
                case "b":
                    allRooms();
                break;

                case "c":
                    realState();
                break;
            }

        } while (!optionsVar.equalsIgnoreCase("d"));

        sc.close();
    }

    /**************************
    FUNCIONES DE LAS LUCES
    ***************************/

    //funcion del menu principal
    public static String options() {
        System.out.println("Lights control:");
        System.out.println("a. Control a room. ");
        System.out.println("b. Control all the rooms. ");
        System.out.println("c. Show the real state of the lights. ");
        System.out.println("d. Exit. ");
        return sc.nextLine();
    }

    //funcion para preguntar por la habitacion elegida 
    public static int roomChoice() {
        int room;
        do {
            System.out.println("i. Choose a room: ");
            System.out.println("  1. Living Room.\n  2. Restroom.\n  3. Kitchen.\n  4. Room 1.\n  5. Room 2.\n  6. Room 3");
            room = sc.nextInt();
            sc.nextLine();
        } while (room < 1 || room > 6);
        return room;
    }

    //funcion para decidir si las luces se encienden o apagan
    public static String chooseLights() {
        String input;
        do {
            System.out.println("ii. Manual - turn on or turn off (on/off): ");
            input = sc.nextLine();
        } while (!input.equalsIgnoreCase("on") && !input.equalsIgnoreCase("off"));
        return input;
    }
    
    //funcion que devuelve el estado actual de las luces
    public static String setRoomLights(String roomName, String currentState){
        if (currentState.equalsIgnoreCase(lights)) {
            System.out.println(roomName + " has already the lights " + lights);

        } else {
            currentState = lights;
            System.out.println(roomName + ": Light turned " + currentState + " correctly");
        }
        return currentState;
    }

    //funcion para actualizar el estado de las luces
    public static void controlRoom() {
        int room = roomChoice();
        lights = chooseLights();

        switch (room) {
            case 1: livingRoom = setRoomLights("Living Room", livingRoom); break;
            case 2: restroom = setRoomLights("Restroom", restroom); break;
            case 3: kitchen = setRoomLights("Kitchen", kitchen); break;
            case 4: room1 = setRoomLights("Room 1", room1); break;
            case 5: room2 = setRoomLights("Room 2", room2); break;
            case 6: room3 = setRoomLights("Room 3", room3); break;
        }
    }

    //funcion para apagar o encender todas las luces
    public static void allRooms() {
        System.out.println("ii. Manual - turn on or turn off (on/off): ");
        allLights = sc.nextLine();
        System.out.println("All the rooms " + allLights + " correctly.");

        livingRoom = allLights;
        restroom = allLights;
        kitchen = allLights;
        room1 = allLights;
        room2 = allLights;
        room3 = allLights;
        
    }

    public static void realState() {
        System.out.println("Living room " + livingRoom);
        System.out.println("Kitchen " + kitchen);
        System.out.println("Restroom " + restroom);
        System.out.println("Room 1 " + room1 + " Room 2 " + room2 + " Room 3 " + room3);
    }
}
