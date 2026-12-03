import 'package:flutter/material.dart';
import 'package:practica_baloncesto/providers/equipo_dos_provider.dart';
import 'package:practica_baloncesto/providers/equipo_uno_provider.dart';
import 'package:practica_baloncesto/screens/home_screen.dart';
import 'package:provider/provider.dart';

void main() => runApp(MultiProvider(
  providers: [
    ChangeNotifierProvider(create: (context) => EquipoUnoProvider()),
    ChangeNotifierProvider(create: (context) => EquipoDosProvider())
  ],
  child: const MyApp()));

class MyApp extends StatelessWidget {
  const MyApp({super.key});

  @override
  Widget build(BuildContext context) {
    return MaterialApp(
      title: 'Marcador',
      home: HomeScreen(),
      debugShowCheckedModeBanner: false,
    );
  }
}