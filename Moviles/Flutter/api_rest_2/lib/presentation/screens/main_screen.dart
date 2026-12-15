import 'package:flutter/material.dart';
import 'package:go_router/go_router.dart';

class MainScreen extends StatelessWidget {
   
  const MainScreen({super.key});
  
  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(title: Text('Menú Principal'),),
      // Definimos el menú lateral
      drawer: Drawer(
        child: ListView(
          padding: .zero,
          children: [
            // Cabecera del menú
            DrawerHeader(
              child: Text("Mi menú"),
            ),
            // Opciones del menu
            ListTile(
              leading: Icon(Icons.home),
              title: Text('Rick & Morty API'),
              onTap: () {
                Navigator.pop(context);
                context.go('/home');
              },
            ),
            ListTile(
              leading: Icon(Icons.car_repair),
              title: Text('Cars API'),
              onTap: () {
                Navigator.pop(context);
                context.go('/cars');
              },
            ),
            ListTile(
              leading: Icon(Icons.home),
              title: Text('Home'),
              onTap: () {
                Navigator.pop(context);
              },
            ),
            ListTile(
              leading: Icon(Icons.person_2),
              title: Text('Mi perfil'),
              onTap: () {
                Navigator.pop(context);
              },
            ),
            ListTile(
              leading: Icon(Icons.settings),
              title: Text('Settings'),
              onTap: () {
                Navigator.pop(context);
              },
            ),
            ListTile(
              leading: Icon(Icons.abc_outlined),
              title: Text('Otra opcion'),
              onTap: () {
                Navigator.pop(context);
              },
            ),

          ],
        ),
      ),
      body: Center(
         child: Text('MainScreen'),
      ),
      
    );
  }
}