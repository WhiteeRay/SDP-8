package model;

import visitor.ProcedureVisitor;

public interface BeautyProcedure {
    String getName();
    double getPrice();
    int getDurationMinutes();
    void accept(ProcedureVisitor visitor);
}
