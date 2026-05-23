
package com.functionalinterface;
import java.util.function.Predicate;
import java.util.function.Function;



public class PredicateInterface {
    public static void main(String[] args) {

        Employe emp = new Employe(1, "thiru", "M", 25000);

        // Predicate for gender
        Predicate<Employe> isMale = (Employe e) -> {
            return e.getGender().equals("M");
        };

        System.out.println(isMale.test(emp));

        // Predicate for salary
        Predicate<Employe> sal =
                (Employe e) -> e.getSalary() >= 20000;

        System.out.println(sal.test(emp));

        // Function to get name
        Function<Employe, String> name = (Employe e) -> {
            return e.getName();
        };

        System.out.println(name.apply(emp));
    }
}