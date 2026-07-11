package edu.espeKSA.reactive_programming.controller;


import edu.espeKSA.reactive_programming.model.ReservationEvent;
import edu.espeKSA.reactive_programming.util.ReservationFilters;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import reactor.core.publisher.Flux;

import java.util.List;


@RestController
@RequestMapping("/api/reservations")
public class ReservationController {


    @GetMapping("/stream")
    public Flux<ReservationEvent> streamReservations() {


        return Flux.just(

                        new ReservationEvent(
                                "001",
                                "Juan Perez",
                                250.0,
                                List.of("juan@gmail.com")
                        ),

                        new ReservationEvent(
                                "002",
                                "Maria Lopez",
                                -50.0,
                                List.of("maria@gmail.com")
                        ),

                        new ReservationEvent(
                                "003",
                                "Carlos Ruiz",
                                120.0,
                                List.of("carlos@gmail.com")
                        ),

                        new ReservationEvent(
                                "004",
                                "Ana Torres",
                                0.0,
                                List.of()
                        ),

                        new ReservationEvent(
                                "005",
                                "Pedro Gomez",
                                300.0,
                                List.of("pedro@gmail.com")
                        )

                )
                .filter(ReservationFilters.validReservation)
                .doOnNext(ReservationFilters.printReservation)
                .defaultIfEmpty(
                        new ReservationEvent(
                                "DEFAULT",
                                "Cliente Default",
                                1.0,
                                List.of("default@email.com")
                        )
                );

    }
}