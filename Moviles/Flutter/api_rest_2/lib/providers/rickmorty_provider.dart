import 'package:api_rest_2/model/personaje.dart';
import 'package:flutter/material.dart';
import 'package:http/http.dart' as http;

class RickMortyProvider extends ChangeNotifier {

  final url = "rickandmortyapi.com";
  List<Personaje> personajes = [];

  Future<void> obtenerPersonajes(int pagina) async {

    final result = await http.get(Uri.https(url, "/api/character", {
      "page": pagina.toString(),
    }));
    final response = personajeResponseFromJson(result.body);

    // Añado a los 20 personajes a la lista
    personajes.addAll(response.results);
    personajes.forEach((element) => print(element.name),);
    notifyListeners();

  }

}