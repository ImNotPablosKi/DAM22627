import 'package:api_rest_2/providers/rickmorty_provider.dart';
import 'package:flutter/material.dart';
import 'package:go_router/go_router.dart';

import 'package:provider/provider.dart';

class HomeScreen extends StatefulWidget {
  const HomeScreen({super.key});

  @override
  State<HomeScreen> createState() => _HomeScreenState();
}

class _HomeScreenState extends State<HomeScreen> {

  bool loaded = false;

  final _controller = ScrollController();

  @override
  void initState() {
    super.initState();
    _cargarDatos();
  }

  int pagina = 1;

  Future<void> _cargarDatos() async {

    // 1. Usamos context.read para llamar al método sobre la instancia REAL del provider
    await context.read<RickMortyProvider>().obtenerPersonajes(pagina);

    // 2. Verificamos que el widget siga en pantalla antes de actualizar el estado
    if (!mounted) return;
    setState(() {
      loaded = true;
    });
  }

  @override
  Widget build(BuildContext context) {

    return Scaffold(
      appBar: AppBar(title: Text("Rick & Morty"), centerTitle: true),
      body: SizedBox(
        // Ocupa todo el espacio del dispositivo
        width: double.infinity,
        height: double.infinity,
        child: loaded
            ? ListaPersonajes()
            : Center(child: CircularProgressIndicator()),
      ),
    );
  }
}

class ListaPersonajes extends StatelessWidget {
  // Constructor corregido
  const ListaPersonajes({super.key});

  @override
  Widget build(BuildContext context) {
    final personajes = context.watch<RickMortyProvider>().personajes;

    return GridView.builder(
      gridDelegate: const SliverGridDelegateWithFixedCrossAxisCount(
        crossAxisCount: 2,
      ),
      itemCount: personajes.length,
      itemBuilder: (context, index) {
        final personaje = personajes[index];
        return GestureDetector(
          onTap: () {
            context.go("detalle", extra: personaje);
          },
          child: Card(
            child: Column(
              children: [
                Expanded(child: Image.network(personaje.image, fit: .cover,)),
                Text(personaje.name, style: TextStyle(fontSize: 16, overflow: .ellipsis),)
              ],
            ),
          ),
        );
      },
    );
  }
}