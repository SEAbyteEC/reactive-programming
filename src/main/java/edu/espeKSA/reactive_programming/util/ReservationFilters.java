package edu.espeKSA.reactive_programming.util;

import edu.espeKSA.reactive_programming.model.ReservationEvent;

import java.util.function.Consumer;
import java.util.function.Predicate;


public class ReservationFilters {


    public static Predicate<ReservationEvent> validReservation =
            event ->
                    event.getPrice() > 0
                            &&
                            !event.getEmails().isEmpty();



    public static Consumer<ReservationEvent> printReservation =
            event ->
                    System.out.println(
                            "Procesando reserva: "
                                    + event
                    );

}