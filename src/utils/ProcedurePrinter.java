package utils;

import model.BeautyProcedure;
import model.Facial;
import model.Haircut;
import model.Manicure;
import visitor.DiscountVisitor;
import visitor.ReportVisitor;


import java.util.List;

public class ProcedurePrinter {




    public static void printProcedures(List<BeautyProcedure> procedures) {
        System.out.println(" Welcome to our Beauty Salon!");
        System.out.println("Here are our available beauty procedures:\n");

        for (BeautyProcedure procedure : procedures) {
            System.out.println(procedure.getName());
            System.out.println("Price: " + procedure.getPrice() + " tg");
            System.out.println("Duration: " + procedure.getDurationMinutes() + " minutes\n");
        }

        System.out.println("We’ll make sure you leave glowing and confident!");
    }


    public void run() {
        List<BeautyProcedure> procedures = List.of(
                new Facial(60.0, 45),
                new Manicure(30.0, 30),
                new Haircut(25.0, 20)
        );


        printProcedures(procedures);

        ReportVisitor report = new ReportVisitor();
        DiscountVisitor discount = new DiscountVisitor();

        System.out.println("=== Detailed Report ===");
        procedures.forEach(p -> p.accept(report));

        procedures.forEach(p -> p.accept(discount));
        System.out.println();
        System.out.println("Total discounted cost: " + discount.getTotalDiscountedCost() + " tg");

    }
}
