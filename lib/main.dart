import 'package:flutter/material.dart';
import 'theme.dart';
import 'accueil_page.dart';

void main() {
  runApp(const AmenaApp());
}

class AmenaApp extends StatelessWidget {
  const AmenaApp({super.key});

  @override
  Widget build(BuildContext context) {
    return MaterialApp(
      debugShowCheckedModeBanner: false,
      title: "Amena",
      theme: amenaTheme(),
      home: const AccueilPage(),
    );
  }
}
