package org.tp.soap.bookingserver.data;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.tp.soap.bookingserver.model.*;
import org.tp.soap.bookingserver.repository.*;

import java.util.Arrays;
import java.util.List;
import java.util.Random;


@Configuration
public class DatabaseInitializer {

    private static final Random rand = new Random();

    private static final List<String> STATIC_IMAGE_URLS = Arrays.asList(
            "https://unsplash.com/fr/photos/un-salon-rempli-de-meubles-et-une-television-a-ecran-plat-nmKPgfIUYtM",
            "https://images.unsplash.com/photo-1583847268964-b28dc8f51f92?w=800&auto=format&fit=crop&q=60&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8M3x8cm9vbXxlbnwwfHwwfHx8MA%3D%3D",
            "https://images.unsplash.com/photo-1564078516393-cf04bd966897?w=800&auto=format&fit=crop&q=60&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8N3x8cm9vbXxlbnwwfHwwfHx8MA%3D%3D",
            "https://images.unsplash.com/photo-1522771739844-6a9f6d5f14af?w=800&auto=format&fit=crop&q=60&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8MTB8fHJvb218ZW58MHx8MHx8fDA%3D",
            "https://plus.unsplash.com/premium_photo-1676968002767-1f6a09891350?w=800&auto=format&fit=crop&q=60&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8MTd8fHJvb218ZW58MHx8MHx8fDA%3D",
            "https://images.unsplash.com/photo-1615874959474-d609969a20ed?w=800&auto=format&fit=crop&q=60&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8Mnx8YmVkcm9vbXxlbnwwfHwwfHx8MA%3D%3D",
            "https://images.unsplash.com/photo-1540518614846-7eded433c457?w=800&auto=format&fit=crop&q=60&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8Nnx8YmVkcm9vbXxlbnwwfHwwfHx8MA%3D%3D",
            "https://images.unsplash.com/photo-1566665797739-1674de7a421a?w=800&auto=format&fit=crop&q=60&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8MTB8fGJlZHJvb218ZW58MHx8MHx8fDA%3D",
            "https://images.unsplash.com/photo-1616594039964-ae9021a400a0?w=800&auto=format&fit=crop&q=60&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8NHx8YmVkcm9vbXxlbnwwfHwwfHx8MA%3D%3D",
            "https://images.unsplash.com/photo-1560185893-a55cbc8c57e8?w=800&auto=format&fit=crop&q=60&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8MTF8fGJlZHJvb218ZW58MHx8MHx8fDA%3D"
    );

    @Bean
    CommandLineRunner initDatabase(
            AgencyRepository agencyRepo,
            CustomerRepository customerRepo,
            HotelRepository hotelRepo,
            RoomRepository roomRepo,
            PartnershipRepository partnershipRepo
    ) {

        return args -> {

            if (agencyRepo.count() > 0) {
                return;
            }


            System.out.println("--- Initialisation de la BDD H2 avec les données ---");

            // --- 1. Créer les Agences ---
            Agency agenceA = agencyRepo.save(new Agency("booking", "pass123", "Booking.com"));
            Agency agenceB = agencyRepo.save(new Agency("expedia", "secret", "Expedia Inc."));

            // --- 2. Créer les Hôtels et leurs Chambres ---

            // --- 3. CRÉER LES HÔTELS ---
            System.out.println("Création des 9 hôtels...");

            Hotel hotelParis = hotelRepo.save(new Hotel(
                    "Le Grand Hôtel de Paris", "10 Rue de la Paix, 75001 Paris", "75001",
                    "France", "48.870, 2.331", 5, "Paris"
            ));

            Hotel hotelParis2 = hotelRepo.save(new Hotel(
                    "Le petit hotel de Paris", "10 Rue de la Paix, 75001 Paris", "75001",
                    "France", "48.870, 2.331", 3, "Paris"
            ));

            Hotel hotelLyon = hotelRepo.save(new Hotel(
                    "Le Petit Coin de Lyon", "5 Avenue Jean Jaurès, 69007 Lyon", "69007",
                    "France", "45.748, 4.846", 3, "Lyon"
            ));

            Hotel hotelMarseille = hotelRepo.save(new Hotel(
                    "Hôtel de la Plage", "12 Corniche Kennedy, 13007 Marseille", "13007",
                    "France", "43.280, 5.362", 5, "Marseille"
            ));

            Hotel hotelBordeaux = hotelRepo.save(new Hotel(
                    "Le Central Bordeaux", "25 Rue Sainte-Catherine, 33000 Bordeaux", "33000",
                    "France", "44.837, -0.575", 4, "Bordeaux"
            ));

            Hotel hotelChamonix = hotelRepo.save(new Hotel(
                    "Auberge du Sommet", "150 Route des Gaillands, 74400 Chamonix", "74400",
                    "France", "45.917, 6.862", 3, "Chamonix"
            ));

            Hotel hotelNice = hotelRepo.save(new Hotel(
                    "Villa Côté d'Azur", "30 Promenade des Anglais, 06000 Nice", "06000",
                    "France", "43.695, 7.258", 5, "Nice"
            ));

            Hotel hotelLille = hotelRepo.save(new Hotel(
                    "Hôtel du Beffroi", "5 Rue de Béthune, 59800 Lille", "59800",
                    "France", "50.632, 3.061", 4, "Lille"
            ));

            Hotel hotelStrasbourg = hotelRepo.save(new Hotel(
                    "Le Kléber", "10 Place Kléber, 67000 Strasbourg", "67000",
                    "France", "48.583, 7.745", 4, "Strasbourg"
            ));

            Hotel hotelToulouse = hotelRepo.save(new Hotel(
                    "Le Capitole", "1 Place du Capitole, 31000 Toulouse", "31000",
                    "France", "43.604, 1.444", 5, "Toulouse"
            ));

            // --- 4. CRÉER LES 140 CHAMBRES ---
            System.out.println("Création des 140 chambres...");

            createRoomsForHotel(roomRepo, hotelParis, 25, 2, 250.0, 500.0, "paris-hotel-room");
            createRoomsForHotel(roomRepo, hotelParis2, 01, 2, 150.0, 500.0, "lyon-hotel-room");
            createRoomsForHotel(roomRepo, hotelLyon, 15, 1, 80.0, 120.0, "lyon-hotel-room");
            createRoomsForHotel(roomRepo, hotelMarseille, 20, 2, 300.0, 600.0, "marseille-sea-view");
            createRoomsForHotel(roomRepo, hotelBordeaux, 15, 2, 140.0, 220.0, "bordeaux-city-room");
            createRoomsForHotel(roomRepo, hotelChamonix, 12, 4, 180.0, 300.0, "chamonix-chalet-room");
            createRoomsForHotel(roomRepo, hotelNice, 10, 2, 450.0, 800.0, "nice-luxury-villa");
            createRoomsForHotel(roomRepo, hotelLille, 18, 2, 130.0, 200.0, "lille-vieux-lille");
            createRoomsForHotel(roomRepo, hotelStrasbourg, 15, 2, 150.0, 250.0, "strasbourg-cathedral");
            createRoomsForHotel(roomRepo, hotelToulouse, 10, 2, 160.0, 300.0, "toulouse-capitole");

            // --- 5. CRÉER LES PARTENARIATS ---
            System.out.println("Création des partenariats...");

            // Agence A (Booking) est partenaire avec tout le monde
            partnershipRepo.save(new Partnership(0.85, hotelParis, agenceA)); // 15%
            partnershipRepo.save(new Partnership(0.90, hotelLyon, agenceA)); // 10%
            partnershipRepo.save(new Partnership(0.88, hotelMarseille, agenceA)); // 12%
            partnershipRepo.save(new Partnership(0.90, hotelBordeaux, agenceA)); // 10%
            partnershipRepo.save(new Partnership(0.85, hotelChamonix, agenceA)); // 15%
            partnershipRepo.save(new Partnership(0.82, hotelNice, agenceA)); // 18%
            partnershipRepo.save(new Partnership(0.89, hotelLille, agenceA));
            partnershipRepo.save(new Partnership(0.91, hotelStrasbourg, agenceA));
            partnershipRepo.save(new Partnership(0.87, hotelToulouse, agenceA));

            // Agence B (Expedia) n'est partenaire qu'avec les hôtels 4 et 5 étoiles
            partnershipRepo.save(new Partnership(0.90, hotelParis, agenceB)); // 5*
            partnershipRepo.save(new Partnership(0.90, hotelMarseille, agenceB)); // 5*
            partnershipRepo.save(new Partnership(0.85, hotelNice, agenceB)); // 5*
            partnershipRepo.save(new Partnership(0.92, hotelBordeaux, agenceB)); // 4*
            partnershipRepo.save(new Partnership(0.92, hotelLille, agenceB)); // 4*
            partnershipRepo.save(new Partnership(0.93, hotelStrasbourg, agenceB)); // 4*
            partnershipRepo.save(new Partnership(0.88, hotelToulouse, agenceB)); // 5*


            System.out.println(agencyRepo.count() + " agences créées.");
            System.out.println(customerRepo.count() + " clients créés.");
            System.out.println(hotelRepo.count() + " hôtels créés.");
            System.out.println(roomRepo.count() + " chambres créées.");
            System.out.println(partnershipRepo.count() + " partenariats créés.");
            System.out.println("--- BDD Prête ! ---");
        };
    }

    /**
     * Méthode utilitaire pour générer des chambres en masse pour un hôtel.
     */
    private void createRoomsForHotel(RoomRepository roomRepo, Hotel hotel,
                                     int numberOfRooms, int defaultBeds,
                                     double basePrice, double maxPrice,
                                     String imageKeyword) {

        for (int i = 1; i <= numberOfRooms; i++) {
            // Génère un numéro de chambre (ex: 101, 102... 201, 202...)
            int roomNumber = ((i - 1) / 10 + 1) * 100 + ((i - 1) % 10 + 1);

            // Fait varier le prix
            double price = basePrice + rand.nextDouble() * (maxPrice - basePrice);

            // Arrondit à 2 décimales
            price = Math.round(price * 100.0) / 100.0;

            // Fait varier le nombre de lits (ex: 1 lit, 2 lits, ou 4 lits)
            int beds;
            if (i % 5 == 0) {
                beds = defaultBeds * 2;
            } else if (i % 3 == 0) {
                beds = defaultBeds + 1;
            } else {
                beds = defaultBeds;
            }

            Room room = new Room(roomNumber, price, beds, false);
            room.setHotel(hotel);

            String imageUrl = STATIC_IMAGE_URLS.get(i % STATIC_IMAGE_URLS.size());
            room.setUrlImage(imageUrl);

            roomRepo.save(room);
        }
    }
}
