import 'package:flutter/material.dart';
import 'theme.dart';
import 'gardien.dart';
import 'reservation_list.dart';

/// Espace adoption : animaux proposés par les associations.
class AdoptionPage extends StatefulWidget {
  const AdoptionPage({super.key});

  @override
  State<AdoptionPage> createState() => _AdoptionPageState();
}

class _AdoptionPageState extends State<AdoptionPage> {
  final List<AnimalAdoption> animaux = const [
    AnimalAdoption("Mimi", "Chat", "2 ans", "SPA Tunis"),
    AnimalAdoption("Rex", "Chien", "4 ans", "Association Patte Blanche"),
    AnimalAdoption("Caramel", "Lapin", "1 an", "Refuge Ariana"),
    AnimalAdoption("Luna", "Chat", "6 mois", "SPA Tunis"),
  ];

  IconData _icone(String espece) {
    switch (espece) {
      case "Lapin":
        return Icons.cruelty_free;
      default:
        return Icons.pets;
    }
  }

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(
        title: const Text("Espace adoption"),
        backgroundColor: AmenaColors.orange,
      ),
      body: ListView.builder(
        padding: const EdgeInsets.all(8),
        itemCount: animaux.length,
        itemBuilder: (context, index) {
          final a = animaux[index];
          final dejaDemande = demandesAdoption.contains(a);
          return Card(
            color: Colors.white,
            child: ListTile(
              leading: CircleAvatar(
                backgroundColor: AmenaColors.orange,
                foregroundColor: Colors.white,
                child: Icon(_icone(a.espece)),
              ),
              title: Text(a.nom,
                  style: const TextStyle(fontWeight: FontWeight.bold)),
              subtitle: Text("${a.espece} · ${a.age}\n${a.association}"),
              isThreeLine: true,
              trailing: dejaDemande
                  ? const Chip(label: Text("Demandé"))
                  : TextButton(
                      onPressed: () {
                        setState(() {
                          demandesAdoption.add(a);
                        });
                        ScaffoldMessenger.of(context).showSnackBar(
                          SnackBar(
                              content: Text(
                                  "Demande d'adoption envoyée pour ${a.nom}")),
                        );
                      },
                      child: const Text("Adopter"),
                    ),
            ),
          );
        },
      ),
    );
  }
}
