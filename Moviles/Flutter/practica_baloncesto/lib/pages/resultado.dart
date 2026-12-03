import 'package:flutter/material.dart';
import 'package:practica_baloncesto/providers/equipo_dos_provider.dart';
import 'package:practica_baloncesto/providers/equipo_uno_provider.dart';
import 'package:provider/provider.dart';

class Resultado extends StatelessWidget {
  const Resultado({super.key});

  @override
  Widget build(BuildContext context) {
    final local = context.watch<EquipoUnoProvider>().contador;
    final visitante = context.watch<EquipoDosProvider>().contador;

    final String mensaje;
    if (local > visitante) {
      mensaje = 'Local GANA';
    } else if (visitante > local) {
      mensaje = 'Visitantes GANAN';
    } else {
      mensaje = 'El partido acaaba en EMPATE';
    }

    return Scaffold(
      body: SafeArea(
        child: Padding(
          padding: const EdgeInsets.all(16),
          child: Column(
            crossAxisAlignment: CrossAxisAlignment.stretch,
            children: [
              const Text(
                'Local - Visitante',
                textAlign: TextAlign.center,
                style: TextStyle(fontSize: 24),
              ),
              Expanded(
                child: Column(
                  mainAxisAlignment: MainAxisAlignment.center,
                  crossAxisAlignment: CrossAxisAlignment.stretch,
                  children: [
                    Text(
                      '$local - $visitante',
                      textAlign: TextAlign.center,
                      style: const TextStyle(fontSize: 72),
                    ),
                    const SizedBox(height: 40),
                    Text(
                      mensaje,
                      textAlign: TextAlign.center,
                      style: const TextStyle(fontSize: 28),
                    ),
                  ],
                ),
              ),
            ],
          ),
        ),
      ),
    );
  }
}