package exo;

import models.Trip;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;


public class Partie4 {

    Function<Trip, Double> priceMapper = trip -> trip.price();
    Function<Trip, String> cityMapper = trip -> trip.city();

    Predicate<Trip> premiumPrice = trip -> trip.price() > 30;
    Predicate<Trip> premiumRating = trip -> trip.rating() > 4;

    public double totalRevenueSequential(List<Trip> trips) {
        // stream()
        return trips.stream().mapToDouble(priceMapper::apply).sum();
    }

    public double totalRevenueParallel(List<Trip> trips) {
        // parallelStream()
        return trips.parallelStream().mapToDouble(priceMapper::apply).sum();
    }

    public Map<String, Long> countByCityParallel(List<Trip> trips) {
        // coder ici
        return trips.parallelStream().collect(Collectors.groupingByConcurrent(cityMapper,Collectors.counting()));
    }

    public List<Trip> premiumTripsParallel(List<Trip> trips) {
        // prix > 30 et rating > 4
        return trips.parallelStream().filter(premiumPrice).filter(premiumRating).toList();
    }
}
