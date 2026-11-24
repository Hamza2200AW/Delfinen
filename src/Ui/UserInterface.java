
package Ui;

import Controller.Controller;
import Domain.ActivityType;
import Domain.Medlem;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Scanner;

public class UserInterface {

    private Controller controller;
    private Scanner scanner;

    public UserInterface() {
        controller = new Controller();
        scanner = new Scanner(System.in);
    }


    public void menu() {
        boolean exit = false;
        while (!exit) {
            System.out.println("1 : add Medlem");
            System.out.println("2 : remove Medlem");
            System.out.println("3 : Find Medlem");
            System.out.println("4 : List Over medlemer");



            String input = scanner.nextLine();
            switch (input) {
                case "1":
                    addMedlem();
                    break;
                case "2":
                    removeMedlem();
                    break;
                case "3":
                    FindMedlem();
                    break;
                case "4":
                   ListOverMedlemer();
                   break;
            }
        }
    }


     public void addMedlem() {
         System.out.println("her kan du operete en ny medlem");
         System.out.println("hvad er fuld navn : ");
         String name ;
         name = scanner.nextLine();

         System.out.println("hvad er adressen");
         String address;
         address = scanner.nextLine();

         System.out.println("hvad er fødselsdag dato");
         LocalDate birthdate;
         DateTimeFormatter formatter1 = DateTimeFormatter.ofPattern("dd-MM-yyyy");
         birthdate = LocalDate.parse(scanner.nextLine(), formatter1);

         System.out.println("typen af aktivity");
         System.out.println("PASSIVE,\n" +
                 "    AKTIV,\n" +
                 "    RESTANCE,\n" +
                 "    MOTIONIST,\n" +
                 "    KONKURRENCESVØMMER,\n" +
                 "    SENIOR,\n" +
                 "    JUNIOR,");
         ActivityType activityType;
         activityType = ActivityType.valueOf(scanner.nextLine());

         System.out.println(" hvad er registrering ");
         LocalDate registrationDato;
         DateTimeFormatter formatter2 = DateTimeFormatter.ofPattern("dd-MM-yyyy");

         registrationDato= LocalDate.parse(scanner.nextLine(),formatter2);

         controller.addMedlem(name, address,birthdate, activityType, registrationDato);
        for (Medlem medlem : controller.getMedlemmer())
         System.out.println(" name : "+medlem.getName()+" , adress: "+medlem.getAddress()+" , medlemnummer: "+medlem.getMembershipNumber()+" , activiti type: "+medlem.getActivityType()+" , registrering dato "+medlem.getRegistrationDato());
}

     public void removeMedlem() {

}

      public void FindMedlem() {

}
public void ListOverMedlemer(){
    System.out.println(" her er der liste over alle mdlemer ");
        for (Medlem medlem : controller.getMedlemmer()){
            System.out.print(medlem.getName());
        }


}


      public void startProgram() {
    System.out.println("hej");
    menu();
 }

// TODO: Indtast medlemsoplysninger
// TODO: Vis alle medlemmer
}
