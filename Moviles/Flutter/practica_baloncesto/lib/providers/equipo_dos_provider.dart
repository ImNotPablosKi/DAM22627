import 'package:flutter/material.dart';

// ChangeNotifier sirve para dar notificaciónes a los widgets cuando su estado cambia
class EquipoDosProvider extends ChangeNotifier {

  // Si se quiere usar provider hay que poder leer el valor del estado de algo y modificarlo
  int _contador = 0;

  // Se tienen que hacer getters y setters para acceder a las variables
  int get contador => _contador;

  void sumar(int cant){
    _contador+=cant;
    // Esto permite notificar de que se ha cambiado un valor para poder actualizar la app
    notifyListeners();
  }

  void restar(){
    _contador--;
    // Esto permite notificar de que se ha cambiado un valor para poder actualizar la app
    notifyListeners();
  }

  void reiniciar() {
    _contador = 0;
    notifyListeners();
  }

}