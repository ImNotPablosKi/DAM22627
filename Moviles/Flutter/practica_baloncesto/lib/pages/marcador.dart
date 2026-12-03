import 'package:flutter/material.dart';
import 'package:practica_baloncesto/providers/equipo_dos_provider.dart';
import 'package:practica_baloncesto/providers/equipo_uno_provider.dart';
import 'package:provider/provider.dart';

class Marcador extends StatelessWidget {
  final VoidCallback onSiguiente;

  const Marcador({super.key, required this.onSiguiente});
  @override
  Widget build(BuildContext context) {
    final equipoUno = context.watch<EquipoUnoProvider>();
    final equipoDos = context.watch<EquipoDosProvider>();

    return Scaffold(
      body: SafeArea(
        child: Padding(
          padding: const EdgeInsets.symmetric(horizontal: 16, vertical: 12),
          child: Column(
            mainAxisAlignment: MainAxisAlignment.spaceEvenly,
            children: [
              const _Titulo('Local'),
              _FilaPuntos(
                puntos: equipoUno.contador,
                onRestar: () => context.read<EquipoUnoProvider>().restar(),
                onSumar1: () => context.read<EquipoUnoProvider>().sumar(1),
                onSumar2: () => context.read<EquipoUnoProvider>().sumar(2),
              ),
              Row(
                children: [
                  SizedBox(
                    width: _anchoBoton,
                    child: _Boton(
                      onPressed: () {
                        context.read<EquipoUnoProvider>().reiniciar();
                        context.read<EquipoDosProvider>().reiniciar();
                      },
                      child: const Icon(Icons.restart_alt, color: Colors.black87),
                    ),
                  ),
                  Expanded(
                    child: Image.asset(
                      'lib/images/basketball.png',
                      height: 110,
                    ),
                  ),
                  SizedBox(
                    width: _anchoBoton,
                    child: _Boton(
                      onPressed: onSiguiente,
                      child: const Icon(Icons.chevron_right,
                          color: Colors.black87),
                    ),
                  ),
                ],
              ),
              _FilaPuntos(
                puntos: equipoDos.contador,
                onRestar: () => context.read<EquipoDosProvider>().restar(),
                onSumar1: () => context.read<EquipoDosProvider>().sumar(1),
                onSumar2: () => context.read<EquipoDosProvider>().sumar(2),
              ),
              const _Titulo('Visitante'),
            ],
          ),
        ),
      ),
    );
  }
}

const double _anchoBoton = 72;

class _Titulo extends StatelessWidget {
  final String texto;
  const _Titulo(this.texto);

  @override
  Widget build(BuildContext context) {
    return Text(
      texto,
      style: const TextStyle(fontSize: 30, fontWeight: FontWeight.bold),
    );
  }
}

class _FilaPuntos extends StatelessWidget {
  final int puntos;
  final VoidCallback onRestar;
  final VoidCallback onSumar1;
  final VoidCallback onSumar2;

  const _FilaPuntos({
    required this.puntos,
    required this.onRestar,
    required this.onSumar1,
    required this.onSumar2,
  });

  @override
  Widget build(BuildContext context) {
    return Row(
      children: [
        SizedBox(
          width: _anchoBoton,
          child: _Boton(onPressed: onRestar, child: const Text('-1')),
        ),
        Expanded(
          child: Text(
            '$puntos',
            textAlign: TextAlign.center,
            style: const TextStyle(fontSize: 64),
          ),
        ),
        SizedBox(
          width: _anchoBoton,
          child: Column(
            children: [
              _Boton(onPressed: onSumar1, child: const Text('+1')),
              const SizedBox(height: 8),
              _Boton(onPressed: onSumar2, child: const Text('+2')),
            ],
          ),
        ),
      ],
    );
  }
}

class _Boton extends StatelessWidget {
  final VoidCallback onPressed;
  final Widget child;

  const _Boton({required this.onPressed, required this.child});

  @override
  Widget build(BuildContext context) {
    return SizedBox(
      width: double.infinity,
      height: 40,
      child: ElevatedButton(
        onPressed: onPressed,
        style: ElevatedButton.styleFrom(
          backgroundColor: Colors.grey.shade300,
          foregroundColor: Colors.black87,
          shape: RoundedRectangleBorder(borderRadius: BorderRadius.circular(4)),
          padding: EdgeInsets.zero,
        ),
        child: child,
      ),
    );
  }
}