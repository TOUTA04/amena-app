import 'package:flutter/material.dart';
import 'theme.dart';
import 'reservation_list.dart';

/// Mes réservations (équivalent de AddedProductsPage du TP5).
class ReservationsPage extends StatefulWidget {
  const ReservationsPage({super.key});

  @override
  State<ReservationsPage> createState() => _ReservationsPageState();
}

class _ReservationsPageState extends State<ReservationsPage> {
  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(title: const Text("Mes réservations")),
      body: Column(
        children: [
          Expanded(
            child: reservations.isEmpty
                ? const Center(
                    child: Text("Aucune réservation pour le moment.",
                        style: TextStyle(color: AmenaColors.ardoise)))
                : ListView.builder(
                    itemCount: reservations.length,
                    itemBuilder: (context, index) {
                      final g = reservations[index];
                      return ListTile(
                        leading: const Icon(Icons.check_circle,
                            color: AmenaColors.vertCanard),
                        title: Text(g.name),
                        subtitle: Text(
                            "${g.ville} · ${g.price.toStringAsFixed(0)} TND / jour"),
                        trailing: IconButton(
                          tooltip: "Annuler",
                          icon: const Icon(Icons.close, color: Colors.red),
                          onPressed: () {
                            setState(() {
                              reservations.removeAt(index);
                            });
                            ScaffoldMessenger.of(context).showSnackBar(
                              SnackBar(
                                  content:
                                      Text("Réservation avec ${g.name} annulée")),
                            );
                          },
                        ),
                      );
                    },
                  ),
          ),
          Padding(
            padding: const EdgeInsets.all(12),
            child: Text(
              "Total : ${totalReservations.toStringAsFixed(0)} TND",
              style: const TextStyle(
                fontSize: 20,
                fontWeight: FontWeight.bold,
                color: AmenaColors.vertCanard,
              ),
            ),
          ),
          ElevatedButton(
            style: ElevatedButton.styleFrom(backgroundColor: AmenaColors.orange),
            onPressed: () {
              setState(() {
                reservations.clear();
              });
              ScaffoldMessenger.of(context).showSnackBar(
                const SnackBar(content: Text("Liste vidée")),
              );
            },
            child: const Text("Vider la liste"),
          ),
          const SizedBox(height: 16),
        ],
      ),
    );
  }
}
