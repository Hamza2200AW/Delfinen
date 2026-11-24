import Controller.Controller;
import Domain.Medlem;
import Ui.UserInterface;

public class Main

{
    public static void main(String[] args)
    {
        Controller controller = new Controller();
        UserInterface ui = new UserInterface();
        ui.startProgram();
    }
}
