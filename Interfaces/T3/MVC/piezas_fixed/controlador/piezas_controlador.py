from modelo.piezasdb import (
    obtener_piezas,
    obtener_tipos,
    insertar_registros
)
from PyQt6.QtWidgets import QMessageBox
from PyQt6.QtCore import QLocale
from PyQt6.QtGui import QDoubleValidator, QIntValidator

class Controller:

    def __init__(self, ventana):

        self.v = ventana # dentro de def __init__ utilizo ventana.
        #Y creo self.v para poder acceder a esta misma ventana desde el resto de funciones

        self.v.campo3.setValidator(QDoubleValidator(0.1, 99.99, 2)) # Minimo, Máximo, Decimales
        self.v.campo4.setValidator(QIntValidator(1, 9999)) # Minimo, Máximo

        self.indice = 0

        # Conectar botones
        ventana.boton1.clicked.connect(self.primero)
        ventana.boton2.clicked.connect(self.ant)
        ventana.boton3.clicked.connect(self.sig)
        ventana.boton4.clicked.connect(self.ult)
        ventana.botonAgregar.clicked.connect(self.limpiar_campos)
        ventana.botonGuardar.clicked.connect(self.guardar_registro)

        ventana.campo1.setEnabled(False)

        self.cargar_combobox()
        self.cargar_datos_db()

    def cargar_combobox(self):

        tipos = obtener_tipos()

        for tipo in tipos:
            self.v.campo5.addItem(tipo[1], tipo[0])

    def cargar_datos_db(self):
        self.resultado = obtener_piezas()

        if self.resultado:
            self.indice = 0
            self.mostrar_registros()

    def primero(self):
        self.indice=0
        self.mostrar_registros()

    def ant(self):
        self.indice-=1
        if self.indice>0:
            self.mostrar_registros()
        else:
            msg=QMessageBox()
            msg.setWindowTitle("Aviso")
            msg.setText("Ya no hay más registros")
            msg.exec()

    def sig(self):
        self.indice+=1
        if self.indice<len(self.resultado):
            self.mostrar_registros()
        else:
            msg=QMessageBox()
            msg.setWindowTitle("Aviso")
            msg.setText("Ya no hay más registros")
            msg.exec()

    def ult(self):
        self.indice=(len(self.resultado)-1)
        self.mostrar_registros()


    def mostrar_registros(self):
        print(self.resultado[self.indice][2])
        self.v.campo1.setText(str(self.resultado[self.indice][0]))
        self.v.campo2.setText(self.resultado[self.indice][1])
        self.v.campo3.setText(
            QLocale().toString(self.resultado[self.indice][2], "f", 2) # "f" de float y 2 decimales
        )
        self.v.campo4.setText(str(self.resultado[self.indice][3]))
        self.v.campo5.setCurrentIndex(self.resultado[self.indice][4]-1)

    def limpiar_campos(self):

        siguiente_id = self.resultado[-1][0] + 1

        self.v.campo1.clear()
        self.v.campo2.clear()
        self.v.campo3.clear()
        self.v.campo4.clear()
        self.v.campo5.setCurrentIndex(-1)
        self.v.campo1.setText(str(siguiente_id))
        self.v.campo1.setFocus()

    def guardar_registro(self):
        nombre = self.v.campo2.text()

        # Llamamos a la funcion que valida el validator que creamos antes
        if self.v.campo3.hasAcceptableInput():
            precio = float(self.v.campo3.text().replace(".", "").replace(",", "."))
        else:
            msg = QMessageBox()
            msg.setWindowTitle("AVISO")
            msg.setText("Número FUERA de los límites")
            msg.exec()
            return

        # Ahora validamos las unidades
        if self.v.campo4.hasAcceptableInput():
            unidades = int(self.v.campo4.text())
        else:
            msg = QMessageBox()
            msg.setWindowTitle("AVISO")
            msg.setText("Número FUERA de los límites")
            msg.exec()
            return

        tipo = self.v.campo5.currentData() # Para "recoger" literalmente un combo se usa currentData()

        insertar_registros(nombre, precio, unidades, tipo)

        # Volver a cargar la BBDD para que se actualizen visualmente los datos y mostrar el final 
        # Osea el nuevo dato que acabamos de meter
        self.resultado = obtener_piezas()
        self.ult()

    