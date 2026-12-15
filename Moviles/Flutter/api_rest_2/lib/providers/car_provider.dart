import 'package:api_rest_2/model/cars/car_model.dart';
import 'package:api_rest_2/services/car_api_service.dart';
import 'package:flutter/material.dart';

class CarProvider extends ChangeNotifier{
  List<Car> listaCoches = [];
  CarService carService = CarService();

  void getCarsData() async {
    listaCoches = await carService.getCars();
    notifyListeners();
  }
}