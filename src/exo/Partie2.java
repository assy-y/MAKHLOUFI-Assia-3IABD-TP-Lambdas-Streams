package exo;

import models.Trip;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Partie2 {

    Function<Trip, String> cityMapper = trip -> trip.city();
    Function<Trip, String> driverMapper = trip -> trip.driverId();
    Function<Trip, Double> priceMapper = trip -> trip.price();
    Function<Trip, Double> durationMapper = trip -> trip.durationMin();

    public Map<String, Long> countByCity(List<Trip> trips) {
        // coder ici
        return trips.stream().collect(Collectors.groupingBy(cityMapper,Collectors.counting()));
    }

    public Map<String, Double> revenueByDriver(List<Trip> trips) {
        // revenu par chauffeur
        // coder ici
        return trips.stream().collect(Collectors.groupingBy(driverMapper,Collectors.summingDouble(priceMapper::apply)));
    }

    public Map<String, Double> avgDurationByCity(List<Trip> trips) {
        // coder ici
        // durée moyenne par ville
        return trips.stream().collect(Collectors.groupingBy(cityMapper,Collectors.averagingDouble(durationMapper::apply)));
    }
}
