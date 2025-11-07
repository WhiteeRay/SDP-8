package visitor;

import model.Facial;
import model.Manicure;
import model.Haircut;

public class ReportVisitor implements ProcedureVisitor {

    @Override
    public void visit(Facial facial) {
        System.out.println(facial.getName() + " — $" + facial.getPrice() + " (" + facial.getDurationMinutes() + " mins)");
    }

    @Override
    public void visit(Manicure manicure) {
        System.out.println(manicure.getName() + " — $" + manicure.getPrice() + " (" + manicure.getDurationMinutes() + " mins)");
    }

    @Override
    public void visit(Haircut haircut) {
        System.out.println(haircut.getName() + " — $" + haircut.getPrice() + " (" + haircut.getDurationMinutes() + " mins)");
    }
}
