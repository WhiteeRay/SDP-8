package model;

import visitor.ProcedureVisitor;

public class Manicure implements BeautyProcedure {
    private final double price;
    private final int duration;

    public Manicure(double price, int duration) {
        this.price = price;
        this.duration = duration;
    }

    @Override
    public String getName() {
        return "Manicure";
    }

    @Override
    public double getPrice() {
        return price;
    }

    @Override
    public int getDurationMinutes() {
        return duration;
    }

    @Override
    public void accept(ProcedureVisitor visitor) {
        visitor.visit(this);
    }
}
