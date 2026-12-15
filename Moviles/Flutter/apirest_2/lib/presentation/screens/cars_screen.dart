import 'package:api_rest_2/providers/car_provider.dart';
import 'package:flutter/material.dart';
import 'package:provider/provider.dart';

class CarsScreen extends StatefulWidget {
   
  const CarsScreen({super.key});

  @override
  State<CarsScreen> createState() => _CarsScreenState();
}

class _CarsScreenState extends State<CarsScreen> {
  @override
  void initState() {
    // TODO: Llamaremos al Provider de Coches
    Provider.of<CarProvider>(context, listen: false).getCarsData();
    super.initState();
  }
  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(title: Text("Cars API"),),
      backgroundColor: Colors.grey,
      body: Stack(
        children: [
          Column(
            children: [
              Text('Lista de Coches a Mostrar'),
              Expanded(
                child: Consumer<CarProvider>(
                  builder: (context, value, child) {
                    // Me aseguro que la lista no esté vacía
                    if ( value.listaCoches.isNotEmpty ){
                      return ListView.builder(
                        itemCount: value.listaCoches.length,
                        itemBuilder: (context, index) {
                          final coche = value.listaCoches[index];
                          return ListTile(
                            title: Text("${coche.make} - ${coche.model}"),
                          );
                        });
                    }
                    return Center(child: CircularProgressIndicator.adaptive());
                  },
                  ),
              )
            ],
          )
        ],
      )
    );
  }
}