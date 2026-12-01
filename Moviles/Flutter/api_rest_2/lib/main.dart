import 'package:api_rest_2/model/personaje.dart';
import 'package:api_rest_2/presentation/screens/home_screen.dart';
import 'package:api_rest_2/presentation/screens/screens.dart';
import 'package:api_rest_2/providers/rickmorty_provider.dart';
import 'package:flutter/material.dart';
import 'package:go_router/go_router.dart';
import 'package:provider/provider.dart';

void main() => runApp(
  MultiProvider(
    providers: [
      ChangeNotifierProvider(create: (context) => RickMortyProvider())
    ],
    child: const MyApp()
  )
  
);

final GoRouter _router = GoRouter(routes: [

  GoRoute(
    path: "/",
    builder: (context, state) {
      return HomeScreen();
    },
    routes: [
      GoRoute(
        path: "/detalle",
        builder: (context, state) {
          final personaje = state.extra as Personaje;
          return DetailScreen( personaje: personaje );
        },
      )
    ]
  )

]);

class MyApp extends StatelessWidget {
  const MyApp({super.key});

  @override
  Widget build(BuildContext context) {
    return MaterialApp.router(
      debugShowCheckedModeBanner: false,
      title: 'Material App',
      darkTheme: ThemeData.dark(),
      theme: ThemeData.dark(),
      routerConfig: _router
    );
  }
}