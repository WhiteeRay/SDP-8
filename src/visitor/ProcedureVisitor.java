package visitor;

import model.Facial;
import model.Manicure;
import model.Haircut;

public interface ProcedureVisitor {
    void visit(Facial facial);
    void visit(Manicure manicure);
    void visit(Haircut haircut);
}
