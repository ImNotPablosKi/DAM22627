import 'package:flutter/material.dart';
import 'package:practica_baloncesto/pages/marcador.dart';
import 'package:practica_baloncesto/pages/resultado.dart';
import 'package:provider/provider.dart';

class HomeScreen extends StatefulWidget {
   
  const HomeScreen({super.key});

  @override
  State<HomeScreen> createState() => _HomeScreenState();
}

class _HomeScreenState extends State<HomeScreen> {
  int _pagActual = 0;

  late final List<Widget> _paginas = [
    Marcador(onSiguiente: () => setState(() => _pagActual = 1)),
    const Resultado(),
  ];

  @override
  Widget build(BuildContext context) {

    return Scaffold(
      appBar: AppBar(
        backgroundColor: const Color.fromARGB(255, 255, 152, 55),
        title: Text("Marcador de baloncesto"),
        titleTextStyle: TextStyle(color: Colors.white, fontSize: 30),
        centerTitle: true,
      ),
      body: _paginas[_pagActual],
      bottomNavigationBar: BottomNavigationBar(
        selectedItemColor: Colors.white,
        backgroundColor: const Color.fromARGB(255, 255, 152, 55),
        onTap: (value) {
          setState(() {
            _pagActual = value;
          });
        },
        currentIndex: _pagActual,
        items: [
          BottomNavigationBarItem(icon: Icon(Icons.sports_basketball), label: "Marcador"),
          BottomNavigationBarItem(icon: Icon(Icons.emoji_events_rounded), label: "Resultado")
        ]
      ),
    );
  }
}