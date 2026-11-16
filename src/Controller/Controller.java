
package Controller;

import Domain.Medlem;
import Domain.SvømmeKlub;
import java.util.ArrayList;

public class Controller {

    private SvømmeKlub svømmeKlub;

    public Controller() {
        svømmeKlub = new SvømmeKlub();
    }

    public ArrayList<Medlem> getMedlemmer() {
        return svømmeKlub.getMedlemmer();
    }

    // TODO: Opret nyt medlem
    // TODO: Find medlem via ID
}
