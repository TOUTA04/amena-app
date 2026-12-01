/// Un gardien d'animaux (équivalent de la classe Product du TP5).
class Gardien {
  final String name;
  final double price; // tarif en TND par jour
  final String ville;
  final List<String> especes; // espèces acceptées
  final double note; // note moyenne /5
  final bool verifie; // badge « Profil vérifié »

  const Gardien(
    this.name,
    this.price, {
    required this.ville,
    required this.especes,
    required this.note,
    this.verifie = false,
  });
}

/// Un animal proposé à l'adoption par une association.
class AnimalAdoption {
  final String nom;
  final String espece;
  final String age;
  final String association;

  const AnimalAdoption(this.nom, this.espece, this.age, this.association);
}
