package visitor;

import model.Facial;
import model.Manicure;
import model.Haircut;

public class DiscountVisitor implements ProcedureVisitor {
    private double totalDiscountedCost = 0.0;

    @Override
    public void visit(Facial facial) {
        totalDiscountedCost += facial.getPrice() * 0.9; // 10% off
    }

    @Override
    public void visit(Manicure manicure) {
        totalDiscountedCost += manicure.getPrice() * 0.85; // 15% off
    }

    @Override
    public void visit(Haircut haircut) {
        totalDiscountedCost += haircut.getPrice() * 0.95; // 5% off
    }

    public double getTotalDiscountedCost() {
        return totalDiscountedCost;
    }
}
