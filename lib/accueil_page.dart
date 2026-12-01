import 'package:flutter/material.dart';
import 'theme.dart';
import 'gardiens_page.dart';
import 'adoption_page.dart';
import 'reservations_page.dart';

/// Écran 1 : Accueil (même principe que l'exercice du TP5).
class AccueilPage extends StatelessWidget {
  const AccueilPage({super.key});

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      body: SafeArea(
        child: Padding(
          padding: const EdgeInsets.all(24),
          child: Column(
            mainAxisAlignment: MainAxisAlignment.center,
            crossAxisAlignment: CrossAxisAlignment.stretch,
            children: [
              Image.asset("assets/images/logo_amena_long.png", height: 90),
              const SizedBox(height: 24),
              const Text(
                "Bienvenue sur Amena",
                textAlign: TextAlign.center,
                style: TextStyle(
                  fontSize: 26,
                  fontWeight: FontWeight.bold,
                  color: AmenaColors.encre,
                ),
              ),
              const SizedBox(height: 8),
              const Text(
                "Trouvez un gardien vérifié pour votre animal\n"
                "ou adoptez un compagnon auprès d'une association.",
                textAlign: TextAlign.center,
                style: TextStyle(fontSize: 15, color: AmenaColors.ardoise),
              ),
              const SizedBox(height: 40),
              ElevatedButton.icon(
                icon: const Icon(Icons.search),
                label: const Text("Trouver un gardien"),
                onPressed: () => Navigator.push(
                  context,
                  MaterialPageRoute(builder: (_) => const GardiensPage()),
                ),
              ),
              const SizedBox(height: 12),
              ElevatedButton.icon(
                icon: const Icon(Icons.pets),
                label: const Text("Espace adoption"),
                style: ElevatedButton.styleFrom(
                  backgroundColor: AmenaColors.orange,
                ),
                onPressed: () => Navigator.push(
                  context,
                  MaterialPageRoute(builder: (_) => const AdoptionPage()),
                ),
              ),
              const SizedBox(height: 12),
              OutlinedButton.icon(
                icon: const Icon(Icons.event_note),
                label: const Text("Mes réservations"),
                style: OutlinedButton.styleFrom(
                  foregroundColor: AmenaColors.vertCanard,
                  side: const BorderSide(color: AmenaColors.vertCanard),
                  padding: const EdgeInsets.symmetric(vertical: 14),
                  shape: RoundedRectangleBorder(
                      borderRadius: BorderRadius.circular(12)),
                ),
                onPressed: () => Navigator.push(
                  context,
                  MaterialPageRoute(builder: (_) => const ReservationsPage()),
                ),
              ),
            ],
          ),
        ),
      ),
    );
  }
}
