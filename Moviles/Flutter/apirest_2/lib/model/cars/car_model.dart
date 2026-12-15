// To parse this JSON data, do
//
//     final car = carFromJson(jsonString);

import 'dart:convert';

List<Car> carFromJson(String str) => List<Car>.from(json.decode(str).map((x) => Car.fromJson(x)));

String carToJson(List<Car> data) => json.encode(List<dynamic>.from(data.map((x) => x.toJson())));

class Car {
    final int? id;
    final int? year;
    final String? make;
    final String? model;
    final String? type;

    Car({
        this.id,
        this.year,
        this.make,
        this.model,
        this.type,
    });

    factory Car.fromJson(Map<String, dynamic> json) => Car(
        id: json["id"],
        year: json["year"],
        make: json["make"],
        model: json["model"],
        type: json["type"],
    );

    Map<String, dynamic> toJson() => {
        "id": id,
        "year": year,
        "make": make,
        "model": model,
        "type": type,
    };
}
