import 'package:api_rest_2/model/personaje.dart';
import 'package:api_rest_2/providers/rickmorty_provider.dart';
import 'package:flutter/material.dart';
import 'package:provider/provider.dart';

class DetailScreen extends StatelessWidget {

  final Personaje personaje;
   
  const DetailScreen({super.key, required this.personaje});
  
  @override
  Widget build(BuildContext context) {

    // Obtenemos el ancho y el alto de la pantalla del dispositivo.
    final size = MediaQuery.of(context).size;

    return Scaffold(
      appBar: AppBar(title: Text( personaje.name ?? 'Sin Nombre' ),),
      body: SizedBox(
        width: double.infinity,
        height: double.infinity,
        child: Column(
          children: [
            SizedBox(
              height: size.height *0.35,
              width: double.infinity,
              child: Hero(
                tag: personaje.id!,
                child: Image.network(
                  personaje.image!,
                  fit: .cover,),
              ),
            ),
            Container(
              padding: EdgeInsets.all(10),
              height: size.height * 0.14,
              width: double.infinity,
              child: Row(
                children: [
                  cardData('Status', personaje.status.toString() =="Status.ALIVE" ? "ALIVE" : "DEAD" ),
                  cardData('Specie', personaje.species.toString() ),
                  cardData('Origin', personaje.origin!.name.toString() ),
                ],
              ),
            ),
            Text('Episodios', style: TextStyle(fontSize: 17),),
            ListaEpisodios(size: size, personaje: personaje)
          ],
        ),
      )
    );
  }
  Expanded cardData(String titulo, String caracteristica) {
    return Expanded(
                  child: Card(
                    child: Column(
                      crossAxisAlignment: .center,
                      mainAxisAlignment: .center,
                      mainAxisSize: .max,
                      children: [
                        Text(titulo),
                        Text( caracteristica, style: TextStyle(overflow: .ellipsis), )
                      ],
                    ),
                  ),
                );
  }
}


class ListaEpisodios extends StatefulWidget {
  const new({super.key, required this.size, required this.personaje});

  final Size size;
  final Personaje personaje;

  @override
  State<ListaEpisodios> createState() => _ListaEpisodiosState();
}

class _ListaEpisodiosState extends State<ListaEpisodios> {

  @override
  void initState() {
    // Hago la llamada a la API usando provider
    final rickMortyProvider = Provider.of<RickMortyProvider>(context, listen: false);
    rickMortyProvider.obtenerEpisodios( widget.personaje );
    super.initState();
  }

  @override
  Widget build(BuildContext context) {
    final rickProvider = Provider.of<RickMortyProvider>(context);
    return SizedBox(
      height: widget.size.height * 0.35,
      child: ListView.builder(
        itemCount: rickProvider.episodios.length,
        itemBuilder: (context, index) {
          final episodio = rickProvider.episodios[index];
          return ListTile(
            leading: Text(episodio.episode!),
            title: Text(episodio.name!),
            trailing: Text(episodio.airDate!),
          );
        },),
    );
  }
}