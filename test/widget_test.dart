import 'package:flutter_test/flutter_test.dart';
import 'package:amena_app/main.dart';
import 'package:amena_app/reservation_list.dart';

void main() {
  testWidgets('Réserver un gardien puis voir mes réservations',
      (WidgetTester tester) async {
    reservations.clear();
    await tester.pumpWidget(const AmenaApp());
    expect(find.text('Bienvenue sur Amena'), findsOneWidget);

    await tester.tap(find.text('Trouver un gardien'));
    await tester.pumpAndSettle();
    await tester.tap(find.text('Sarra B.'));
    await tester.pump();
    expect(find.text('Garde réservée avec Sarra B.'), findsOneWidget);
    expect(reservations.length, 1);

    // Filtre « Lapin » : seuls les gardiens qui acceptent les lapins
    await tester.tap(find.text('Lapin'));
    await tester.pump();
    expect(find.text('Youssef K.'), findsNothing);
    expect(find.text('Mariem H.'), findsOneWidget);
  });

  testWidgets('Demande d\'adoption', (WidgetTester tester) async {
    await tester.pumpWidget(const AmenaApp());
    await tester.tap(find.text('Espace adoption'));
    await tester.pumpAndSettle();
    await tester.tap(find.text('Adopter').first);
    await tester.pump();
    expect(find.text('Demandé'), findsOneWidget);
  });
}
