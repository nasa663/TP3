package parking;

public class TestParking {
    public static void main(String[] args) {

        
        Vehicule[] v = new Vehicule[4];

       
        v[0] = new Voiture("12A34", "Renault", 5);
        v[1] = new Voiture("56B78", "Peugeot", 3);
        v[2] = new Moto("11C22",  "Yamaha",   true);
        v[3] = new Camion("99D00", "Volvo",    12.5);

       
        System.out.println(" Tous les véhicules ");
        for (Vehicule vehicule : v) {
            vehicule.stationner();
            vehicule.afficher();
            System.out.println("---");
        }

        
        System.out.println(" Voitures uniquement ");
        for (Vehicule vehicule : v) {
            if (vehicule instanceof Voiture) {
                Voiture voiture = (Voiture) vehicule;
                voiture.afficher();
            }
        }

        
        System.out.println("\n Test downcasting ");
        Vehicule x = new Moto("11C22", "Yamaha", true);
        
        if (x instanceof Voiture) {
            Voiture v1 = (Voiture) x;
            System.out.println("Downcasting réussi !");
        } else {
            System.out.println("Impossible : x est une " + x.getClass().getSimpleName()
                               + ", pas une Voiture.");
        }
    }
}
