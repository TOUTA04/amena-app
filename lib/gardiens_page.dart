import 'package:flutter/material.dart';
import 'theme.dart';
import 'gardien.dart';
import 'reservation_list.dart';
import 'reservations_page.dart';

/// Liste des gardiens (équivalent de CataloguePage du TP5).
class GardiensPage extends StatefulWidget {
  const GardiensPage({super.key});

  @override
  State<GardiensPage> createState() => _GardiensPageState();
}

class _GardiensPageState extends State<GardiensPage> {
  final List<Gardien> gardiens = const [
    Gardien("Sarra B.", 35,
        ville: "Tunis", especes: ["Chat", "Chien"], note: 4.9, verifie: true),
    Gardien("Youssef K.", 30,
        ville: "Ariana", especes: ["Chien"], note: 4.7, verifie: true),
    Gardien("Mariem H.", 25,
        ville: "La Marsa", especes: ["Chat", "Lapin"], note: 4.8, verifie: true),
    Gardien("Ahmed T.", 20,
        ville: "Sousse", especes: ["Oiseau", "Chat"], note: 4.5),
    Gardien("Ines M.", 40,
        ville: "Nabeul", especes: ["Chien", "Chat", "Lapin"], note: 5.0, verifie: true),
  ];

  // Filtre par espèce (personnalisation inspirée du matching Amena)
  String _filtre = "Tous";
  final List<String> _especes = const ["Tous", "Chat", "Chien", "Lapin", "Oiseau"];

  Future<void> _ouvrirReservations() async {
    // Ferme le SnackBar en cours pour qu'il ne cache pas le bouton "Vider la liste"
    ScaffoldMessenger.of(context).hideCurrentSnackBar();
    await Navigator.push(
      context,
      MaterialPageRoute(builder: (_) => const ReservationsPage()),
    );
    setState(() {}); // rafraîchir le badge au retour
  }

  @override
  Widget build(BuildContext context) {
    final liste = _filtre == "Tous"
        ? gardiens
        : gardiens.where((g) => g.especes.contains(_filtre)).toList();

    return Scaffold(
      appBar: AppBar(
        title: const Text("Trouver un gardien"),
        actions: [
          IconButton(
            tooltip: "Mes réservations",
            icon: Badge(
              isLabelVisible: reservations.isNotEmpty,
              label: Text("${reservations.length}"),
              backgroundColor: AmenaColors.orange,
              child: const Icon(Icons.event_note),
            ),
            onPressed: _ouvrirReservations,
          ),
        ],
      ),
      body: Column(
        children: [
          SizedBox(
            height: 56,
            child: ListView(
              scrollDirection: Axis.horizontal,
              padding: const EdgeInsets.symmetric(horizontal: 8, vertical: 8),
              children: _especes
                  .map((e) => Padding(
                        padding: const EdgeInsets.symmetric(horizontal: 4),
                        child: ChoiceChip(
                          label: Text(e),
                          selected: _filtre == e,
                          selectedColor: AmenaColors.vertCanard,
                          labelStyle: TextStyle(
                              color: _filtre == e
                                  ? Colors.white
                                  : AmenaColors.encre),
                          onSelected: (_) => setState(() => _filtre = e),
                        ),
                      ))
                  .toList(),
            ),
          ),
          Expanded(
            child: liste.isEmpty
                ? const Center(child: Text("Aucun gardien pour cette espèce."))
                : ListView.builder(
                    padding: const EdgeInsets.symmetric(horizontal: 8),
                    itemCount: liste.length,
                    itemBuilder: (context, index) {
                      final g = liste[index];
                      return Card(
                        color: Colors.white,
                        child: ListTile(
                          leading: CircleAvatar(
                            backgroundColor: AmenaColors.vertCanard,
                            foregroundColor: Colors.white,
                            child: Text(g.name[0]),
                          ),
                          title: Row(
                            children: [
                              Flexible(
                                child: Text(g.name,
                                    style: const TextStyle(
                                        fontWeight: FontWeight.bold)),
                              ),
                              if (g.verifie) ...[
                                const SizedBox(width: 6),
                                const Icon(Icons.verified,
                                    size: 18, color: AmenaColors.vertCanard),
                              ],
                            ],
                          ),
                          subtitle: Text(
                            "${g.ville} · ${g.especes.join(', ')}\n"
                            "★ ${g.note.toStringAsFixed(1)} · ${g.price.toStringAsFixed(0)} TND / jour",
                          ),
                          isThreeLine: true,
                          trailing: const Icon(Icons.add_circle,
                              color: AmenaColors.orange),
                          onTap: () {
                            setState(() {
                              reservations.add(g);
                            });
                            ScaffoldMessenger.of(context).hideCurrentSnackBar();
                            ScaffoldMessenger.of(context).showSnackBar(
                              SnackBar(
                                content: Text("Garde réservée avec ${g.name}"),
                                duration: const Duration(seconds: 1),
                              ),
                            );
                          },
                        ),
                      );
                    },
                  ),
          ),
        ],
      ),
    );
  }
}
