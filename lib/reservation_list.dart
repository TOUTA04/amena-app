import 'gardien.dart';

/// Liste globale en mémoire des gardes réservées (équivalent de addedProducts).
List<Gardien> reservations = [];

/// Liste globale des demandes d'adoption envoyées.
List<AnimalAdoption> demandesAdoption = [];

/// Montant total des réservations (1 jour par réservation).
double get totalReservations => reservations.fold(0, (s, g) => s + g.price);
