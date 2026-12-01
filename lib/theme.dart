import 'package:flutter/material.dart';

/// Charte graphique Amena (voir rapport, tableau 13).
class AmenaColors {
  static const Color vertCanard = Color(0xFF1E7F74); // principale : boutons, liens, menu
  static const Color orange = Color(0xFFF28C38); // secondaire : adoption, accents
  static const Color encre = Color(0xFF1D2B36); // texte
  static const Color ardoise = Color(0xFF6B7785); // texte secondaire
  static const Color creme = Color(0xFFF7F5F0); // fond
}

ThemeData amenaTheme() {
  return ThemeData(
    useMaterial3: true,
    colorScheme: ColorScheme.fromSeed(
      seedColor: AmenaColors.vertCanard,
      primary: AmenaColors.vertCanard,
      secondary: AmenaColors.orange,
      surface: Colors.white,
    ),
    scaffoldBackgroundColor: AmenaColors.creme,
    appBarTheme: const AppBarTheme(
      backgroundColor: AmenaColors.vertCanard,
      foregroundColor: Colors.white,
      centerTitle: true,
    ),
    elevatedButtonTheme: ElevatedButtonThemeData(
      style: ElevatedButton.styleFrom(
        backgroundColor: AmenaColors.vertCanard,
        foregroundColor: Colors.white,
        padding: const EdgeInsets.symmetric(horizontal: 24, vertical: 14),
        shape: RoundedRectangleBorder(borderRadius: BorderRadius.circular(12)),
      ),
    ),
    textTheme: const TextTheme(
      bodyMedium: TextStyle(color: AmenaColors.encre),
    ),
  );
}
