import java.util.Scanner;
public class PE04_CasconFernando {
    //variables globales
    static Scanner sc = new Scanner(System.in);
    static String lightsMenu = "";
    static String lights = "";
    static String livingRoom = "off", restroom = "off", kitchen = "off", room1 = "off", room2 = "off", room3 = "off";
    static String allLights = "off";

    public static void main(String[] args) {
        //variables locales
        int houseMenu = 0;
        String temperatureMenu;
        int tempLivingRoom = 20;
        int tempRestroom = 20;
        int tempKitchen = 20;
        int tempRoom1 = 20;
        int tempRoom2 = 20;
        int tempRoom3 = 20;
        int currentTemperature = 20;
        int heatingStatus = 1; 
        String blindsMenu = "";
        String blindState = "closed";

        do {
            houseMenu = houseOptions();
            switch(houseMenu) {
                case 1:
                    do {
                        temperatureMenu = temperatureOptions();
                        switch (temperatureMenu) {
                            case "1":
                                // Encender o apagar calefacción
                                heatingStatus = temperatureStatus();
                                if (heatingStatus == 1) {
                                    System.out.println("Heating turned ON.");
                                } else {
                                    System.out.println("Heating turned OFF.");
                                }
                            break;

                            case "2":
                                // Ajustar toda la casa
                                if (heatingStatus == 2) {
                                    System.out.println("Heating is OFF. Please turn it ON first.");
                                } else {
                                    currentTemperature = updateTemperature(currentTemperature);
                                    tempLivingRoom = tempRestroom = tempKitchen = tempRoom1 = tempRoom2 = tempRoom3 = currentTemperature;
                                    System.out.println("All house temperature set to " + currentTemperature + "°C");
                                }
                            break;

                            case "3":
                                // Ajustar una habitación
                                if (heatingStatus == 2) {
                                    System.out.println("Heating is OFF. Please turn it ON first.");
                                } else {
                                    int selectedRoom = roomChoice();
                                    switch (selectedRoom) {
                                        case 1: 
                                            tempLivingRoom = updateTemperatureRoom(1, tempLivingRoom, tempRestroom, tempKitchen, tempRoom1, tempRoom2, tempRoom3); 
                                        break;
                                        case 2: 
                                            tempRestroom = updateTemperatureRoom(2, tempLivingRoom, tempRestroom, tempKitchen, tempRoom1, tempRoom2, tempRoom3); 
                                        break;
                                        case 3: 
                                            tempKitchen = updateTemperatureRoom(3, tempLivingRoom, tempRestroom, tempKitchen, tempRoom1, tempRoom2, tempRoom3); 
                                        break;
                                        case 4: 
                                            tempRoom1 = updateTemperatureRoom(4, tempLivingRoom, tempRestroom, tempKitchen, tempRoom1, tempRoom2, tempRoom3); 
                                        break;
                                        case 5: 
                                            tempRoom2 = updateTemperatureRoom(5, tempLivingRoom, tempRestroom, tempKitchen, tempRoom1, tempRoom2, tempRoom3); 
                                        break;
                                        case 6: 
                                            tempRoom3 = updateTemperatureRoom(6, tempLivingRoom, tempRestroom, tempKitchen, tempRoom1, tempRoom2, tempRoom3); 
                                        break;
                                    }
                                }
                            break;

                            case "4":
                                // Ver temperaturas actuales
                                System.out.println("Current house temperature: " + currentTemperature + "°C");
                                System.out.println("Living Room: " + tempLivingRoom + "°C");
                                System.out.println("Restroom: " + tempRestroom + "°C");
                                System.out.println("Kitchen: " + tempKitchen + "°C");
                                System.out.println("Room 1: " + tempRoom1 + "°C");
                                System.out.println("Room 2: " + tempRoom2 + "°C");
                                System.out.println("Room 3: " + tempRoom3 + "°C");
                            break;
                        }
                    } while (!temperatureMenu.equalsIgnoreCase("5")); // “Return to main menu”
                break;

                case 2:
                    do {
                        //menu de las persianas
                        System.out.println("Blinds control:");
                        System.out.println("a. Open all blinds");
                        System.out.println("b. Close all blinds");
                        System.out.println("c. Return to main menu");

                        blindsMenu = sc.nextLine();

                        switch (blindsMenu.toLowerCase()) {
                            case "a":
                                blindState = "open";
                                System.out.println("All blinds opened.");
                            break;
                            case "b":
                                blindState = "closed";
                                System.out.println("All blinds closed.");
                            break;
                        }

                        System.out.println("Current blinds state: " + blindState);

                    } while (!blindsMenu.equalsIgnoreCase("c"));
                break;

                case 3:
                    do {
                        //caso de las luces
                        lightsMenu = options();
                        switch (lightsMenu.toLowerCase()) {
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
                    } while (!lightsMenu.equalsIgnoreCase("d"));
                break;
            }     
               
        } while (houseMenu != 4);
        sc.close();
    }

    //funcion de las opciones del main menu
    public static int houseOptions() {
        int option = 0;
        System.out.println("Welcome!");
        System.out.println("Please, choose your desired option");
        System.out.println("1. Temperature \n2. Blinds \n3. Lights \n4. Exit");

        option = sc.nextInt();
        sc.nextLine();
        return option;
    }

    /*****************************
    FUNCIONES DE LA CALEFACCION
    ******************************/
    //opciones iniciales
    public static String temperatureOptions() {
        System.out.println("Temperature menu:");
        System.out.println("1. Turn on/off");
        System.out.println("2. Adjust all the house");
        System.out.println("3. Adjust a room");
        System.out.println("4. View current temperature");
        System.out.println("5. Return to main menu");
        return sc.nextLine();
    }

    //Encender o apagar calefaccion
    public static int temperatureStatus() {
        int status = 0;
        System.out.println("1. Turn on");
        System.out.println("2. Turn off");

        status = sc.nextInt();
        sc.nextLine();
        return status;
    }

    //menu de subir o bajar calefaccion
    public static int generalTemperatureMenu() {
        int option;

        System.out.println("1. Increase by 1.");
        System.out.println("2. Increase by 2");
        System.out.println("3. Decrease by 1");
        System.out.println("4. Decrease by 2.");
        System.out.println("5. Insert temperature");

        option = sc.nextInt();
        sc.nextLine();
        return option;
    }

    //funcion para subir o bajar calefaccion y que se guarde en variables
    public static int updateTemperature(int currentTemperature) {
        int option = generalTemperatureMenu();

        switch (option) {
            case 1: currentTemperature += 1;
            break;
            case 2: currentTemperature += 2;
            break;
            case 3: currentTemperature -= 1;
            break;
            case 4: currentTemperature -= 2;
            break;
            case 5: 
            System.out.println("Insert temperature:");
            currentTemperature = sc.nextInt();
            sc.nextLine();
        }
        return currentTemperature;
    }

    //cambiar la temperatura por habitacion
    public static int updateTemperatureRoom(int room, int tempLivingRoom, int tempRestroom, int tempKitchen, int tempRoom1, int tempRoom2, int tempRoom3) {
        int currentTemp = 0;
        String roomName = "";

        switch (room) {
            case 1: 
                currentTemp = tempLivingRoom; 
                roomName = "Living Room"; 
            break;
            case 2: 
                currentTemp = tempRestroom; 
                roomName = "Restroom"; 
            break;
            case 3: 
                currentTemp = tempKitchen; 
                roomName = "Kitchen"; 
            break;
            case 4: 
                currentTemp = tempRoom1; 
                roomName = "Room 1"; 
            break;
            case 5: 
                currentTemp = tempRoom2; 
                roomName = "Room 2"; 
            break;
            case 6: 
                currentTemp = tempRoom3; 
                roomName = "Room 3"; 
            break;
        }

        int option = generalTemperatureMenu();

            switch (option) {
                case 1: 
                    currentTemp += 1; 
                break;
                case 2: 
                    currentTemp += 2; 
                break;
                case 3: 
                    currentTemp -= 1; 
                break;
                case 4: 
                    currentTemp -= 2; 
                break;
                case 5:
                    System.out.println("Insert temperature for " + roomName + ":");
                    currentTemp = sc.nextInt();
                    sc.nextLine();
                break;
            }

            System.out.println(roomName + " temperature is now " + currentTemp + "°C");
            return currentTemp;
        }

    /**************************
    FUNCIONES DE LAS PERSIANAS (BLINDS)
    ***************************/

    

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
        String lightState;
        do {
            System.out.println("ii. Manual - turn on or turn off (on/off): ");
            lightState = sc.nextLine();
        } while (!lightState.equalsIgnoreCase("on") && !lightState.equalsIgnoreCase("off"));
        return lightState;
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
        System.out.println("All rooms turned " + allLights + " correctly.");

        livingRoom = allLights;
        restroom = allLights;
        kitchen = allLights;
        room1 = allLights;
        room2 = allLights;
        room3 = allLights;
        
    }

    //funcion de mensajes finales
    public static void realState() {
        System.out.println("Living room: " + livingRoom);
        System.out.println("Kitchen: " + kitchen);
        System.out.println("Restroom: " + restroom);
        System.out.println("Room 1: " + room1 + " ,Room 2: " + room2 + " ,Room 3: " + room3);
    }
}
