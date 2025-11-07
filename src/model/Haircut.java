package model;

import visitor.ProcedureVisitor;

public class Haircut implements BeautyProcedure {
    private final double price;
    private final int duration;

    public Haircut(double price, int duration) {
        this.price = price;
        this.duration = duration;
    }

    @Override
    public String getName() {
        return "Haircut";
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
