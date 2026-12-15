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

  final scrollController = ScrollController(); // Este controlador me servirá para saber cuando llego abajo
  int pagina = 1;
  bool isLoading = false; 

  @override
  void initState() {
    super.initState();
    final rickAndMortyProvider = Provider.of<RickMortyProvider>(context, listen: false);
    rickAndMortyProvider.obtenerPersonajes(pagina);
    scrollController.addListener(() async {
      if ( scrollController.position.pixels == scrollController.position.maxScrollExtent ){
        setState(() {
          isLoading = true;
        });
        pagina++;
        await rickAndMortyProvider.obtenerPersonajes( pagina );
        setState(() {
          isLoading = false;
        });
      }
    },);

  }

  @override
  Widget build(BuildContext context) {

    final rickAndMortyProvider = Provider.of<RickMortyProvider>(context);
    return Scaffold(
      appBar: AppBar(
        title: Text('Rick & Morty'),
        centerTitle: true,),
        body: SizedBox(
          height: double.infinity,
          width: double.infinity,
          child: rickAndMortyProvider.personajes.isNotEmpty 
                ? ListaPersonajes(
                  controller: scrollController,
                  isLoading: isLoading,
                  rickmortyProvider: rickAndMortyProvider,
                )
                : Center(child: CircularProgressIndicator.adaptive(),)
        )
        
    );
  }
}

class ListaPersonajes extends StatelessWidget {
  const new({
    super.key,
    required this._controller,
    required this.rickmortyProvider,
    required this.isLoading
  });

  final RickMortyProvider rickmortyProvider;
  final ScrollController _controller;
  final bool isLoading;

  @override
  Widget build(BuildContext context) {
    return GridView.builder(
          gridDelegate: SliverGridDelegateWithFixedCrossAxisCount(
            crossAxisCount: 2,
            childAspectRatio: 0.87,
            mainAxisSpacing: 10,
            crossAxisSpacing: 10 
            ), 
          itemCount: isLoading 
            ? rickmortyProvider.personajes.length + 2
            : rickmortyProvider.personajes.length,
          controller: _controller,
          itemBuilder: (context, index) {

            if ( index < rickmortyProvider.personajes.length ) {
              final personaje = rickmortyProvider.personajes[index];
              return GestureDetector(
                onTap: () {
                  context.go('detalle', extra: personaje);
                },
                child: Card(
                  child: Column(
                    children: [
                      Expanded(
                            child: Hero(

                              tag: personaje.id!,
                              child: FadeInImage(
                                  placeholder: AssetImage('assets/portal.gif'), 
                                  image: NetworkImage(personaje.image ?? 'assets/portal.gif'),
                              ),
                            ),
                          ),
                      Text( personaje.name!, style: TextStyle(fontSize: 16, overflow: .ellipsis),),
                    ],
                  )
                ),
              );
            } else {
              return Center( child: CircularProgressIndicator.adaptive(),);
            }
            
          },
        );
  }
}