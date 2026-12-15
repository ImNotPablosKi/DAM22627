import 'package:api_rest_2/model/episodio.dart';
import 'package:api_rest_2/model/personaje.dart';
import 'package:flutter/material.dart';
import 'package:http/http.dart' as http;

class RickMortyProvider extends ChangeNotifier {

  final url = 'rickandmortyapi.com';
  List<Personaje> personajes = [];
  List<Episodio> episodios = [];

  //////////////////////////////////////////////
  /// Obtenemos los personajes del provider
  /// pasándole el número de página
  ////////////////////////////////////////////// 
  Future<void> obtenerPersonajes(int pagina) async {
    if ( pagina > 41 ) return;
    try {
        final result = await http.get(Uri.https(url, "/api/character", {
        'page': pagina.toString(),
      }));
      final response = personajeResponseFromJson(result.body);
      // Añado los 20 personajes a la lista
      personajes.addAll(response.results!);
    } catch (e) {
      rethrow; // La pantalla se entera y no avanza de pagina
    }
    
    notifyListeners();
  }

  //////////////////////////////////////////////
  /// Obtenemos los episodios pasándole
  /// el personaje
  ////////////////////////////////////////////// 
  Future<List<Episodio>> obtenerEpisodios( Personaje personaje) async {
    episodios = [];
    for ( var i = 0; i < personaje.episode!.length; i++){
      final result = await http.get(Uri.parse(personaje.episode![i]));
      final response = episodioFromJson(result.body);
      episodios.add(response);
      notifyListeners();
    }
    return episodios;
  }

}