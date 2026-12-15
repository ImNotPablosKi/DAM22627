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
      backgroundColor: Colors.grey,
      body: SizedBox(
        height: double.infinity,
        width: double.infinity,
        child: Stack(
          children: [
            SingleChildScrollView(
              child: Column(
                children: [
                  Text('Lista de Coches a Mostrar'),
                  Consumer<CarProvider>(
                    builder: (context, value, child) {
                      // Me aseguro que la lista no esté vacía
                      if ( value.listaCoches.isNotEmpty ){
                        return Text('Tengo La lista llena de coches');
                      }
                      return Text(' La lista está vacia');
                    },
                    )
                ],
              ),
            )
          ],
        ),
      )
    );
  }
}