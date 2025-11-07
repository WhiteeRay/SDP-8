package model;

import visitor.ProcedureVisitor;

public class Facial implements BeautyProcedure {
    private final double price;
    private final int duration;

    public Facial(double price, int duration) {
        this.price = price;
        this.duration = duration;
    }

    @Override
    public String getName() {
        return "Facial Treatment";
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
