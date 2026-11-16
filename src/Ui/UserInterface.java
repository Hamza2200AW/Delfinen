
package Ui;

import Controller.Controller;
import java.util.Scanner;

public class UserInterface {

    private Controller controller;
    private Scanner scanner;

    public UserInterface() {
        controller = new Controller();
        scanner = new Scanner(System.in);
    }

    public void startProgram() {
        // TODO: Lav menu
    }

    // TODO: Indtast medlemsoplysninger
    // TODO: Vis alle medlemmer
}
