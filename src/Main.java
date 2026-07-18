import factory.TripFactory;
import models.Trip;
import exo.Partie1;
import exo.Partie2;
import exo.Partie3;
import exo.Partie4;

void main() {

    // appeler les méthodes des exos ici
    // pour tester si ça marche bien, générer une liste de 10 éléments et afficher le résultat
    List<Trip> trips = TripFactory.generateTrips(10);

    Partie1 p1 = new Partie1();

    System.out.println("Longs et chers :");
    System.out.println(p1.longAndExpensiveTrips(trips));

    System.out.println("\nMauvais trajets :");
    System.out.println(p1.badTrips(trips));

    System.out.println("\nTrajets récents :");
    System.out.println(p1.recentTrips(trips));


    Partie2 p2 = new Partie2();

    System.out.println("Nombre par ville :");
    System.out.println(p2.countByCity(trips));

    System.out.println("\nRevenu par chauffeur :");
    System.out.println(p2.revenueByDriver(trips));

    System.out.println("\nDurée moyenne par ville :");
    System.out.println(p2.avgDurationByCity(trips));

    Partie3 partie3 = new Partie3();

    System.out.println("=== Top 10 trajets les plus chers ===");
    partie3.top10ExpensiveTrips(trips)
            .forEach(System.out::println);


    System.out.println("\n=== Meilleur trajet ===");
    partie3.bestTrip(trips)
            .ifPresent(System.out::println);

    Partie4 partie4 = new Partie4();


    System.out.println("=== Revenu total (stream) ===");
    System.out.println(partie4.totalRevenueSequential(trips));


    System.out.println("\n=== Revenu total (parallelStream) ===");
    System.out.println(partie4.totalRevenueParallel(trips));


    System.out.println("\n=== Nombre de trajets par ville (parallel) ===");
    System.out.println(partie4.countByCityParallel(trips));


    System.out.println("\n=== Trajets premium (parallel) ===");
    partie4.premiumTripsParallel(trips)
            .forEach(System.out::println);
}
