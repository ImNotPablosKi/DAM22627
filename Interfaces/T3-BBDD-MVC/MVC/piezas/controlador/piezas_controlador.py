from modelo.piezasdb import (
    obtenerPiezas,
    obtenerTipos
)

from PyQt6.QtWidgets import QMessageBox

class Controller:

    def __init__(self, ventana):
        
        self.v = ventana
        self.actual = 0

        self.v.comboTipo.setEnabled(False)
        self.v.btnAdelante.clicked.connect(self.irAlFinal)
        self.v.btnAtras.clicked.connect(self.irAlInicio)
        self.v.btnAnterior.clicked.connect(self.anterior)
        self.v.btnSiguiente.clicked.connect(self.siguiente)

        self.rellenarCombo()
        self.cargarDatos()

    def cargarDatos(self):
        self.resultados = obtenerPiezas()
        self.ponerDatos(self.resultados[self.actual])    

    def ponerDatos(self, dato):
            self.v.editId.setText(str(dato[0]))
            self.v.editNombre.setText(dato[1])
            self.v.editPrecio.setText(str(dato[2]))
            self.v.editUnidades.setText(str(dato[3]))
    
            # OLVIDO todo lo anterior porque @Hecprooll sabe programar de verdad
            self.v.comboTipo.setCurrentIndex(dato[4]-1)
            
            # findData busca el índice del combo cuyo dato oculto coincida con dato[4] q es el tipo
            # Por lo q mientras no devuelva un -1 (que NO debería pero vete tu a saber) ponemos ese índice como el actual
            # indice = self.comboTipo.findData(dato[4])
            # if indice != -1:
            #     self.comboTipo.setCurrentIndex(indice)
    
    
    def rellenarCombo(self):

        self.resultados2 = obtenerTipos()

        for tipo in self.resultados2:
            # El segundo parámetro de addItem guarda un valor oculto asociado a lo que que sea que hayas puesto primero
            # Guardar el nombre visible tipo[1] y su ID oculto tipo[0]
            self.comboTipo.addItem(tipo[1], tipo[0]) # Este segundo parametro al final no es necesario

    def anterior(self):
            # Comprobar que el index no es el primero o no podré retroceder más
            if (self.actual > 0):
                self.actual -= 1
                # Una vez he modificado el index actual, se lo paso a resultados para que me cambie los datos
                self.ponerDatos(self.resultados[self.actual])
        
    def siguiente(self):
        # Comprobar que el index no es el final de los datos, pues no podré avanzar si no hay nada más
        if (self.actual < len(self.resultados) - 1):
            self.actual += 1
            self.ponerDatos(self.resultados[self.actual])
        
    def irAlInicio(self):
        # Simplemente decirle al index que sea 0
        self.actual = 0
        self.ponerDatos(self.resultados[self.actual])
        
    def irAlFinal(self):
        # Poner el índice al final del todo
        self.actual = len(self.resultados) -1
        self.ponerDatos(self.resultados[self.actual])    
            
    