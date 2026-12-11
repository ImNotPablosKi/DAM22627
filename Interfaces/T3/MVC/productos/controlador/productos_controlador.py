from modelo.productosdb import (
    obtener_productos,
    obtener_marcas,
    obtener_categorias,
    
)



from vista.ventana_ui import Ui_MainWindow
from PyQt6.QtCore import QLocale
from PyQt6.QtCore import QSize, Qt
from PyQt6.QtWidgets import QButtonGroup, QStyleFactory , QStatusBar, QApplication, QMainWindow, QHBoxLayout, QWidget, QVBoxLayout, QPushButton, QRadioButton, QGroupBox, QGridLayout, QStackedLayout, QTabWidget, QLabel, QLineEdit, QTextEdit, QCheckBox, QToolBar, QDialog
from PyQt6.QtGui import QDoubleValidator, QIntValidator
        
class MainWindow(QMainWindow, Ui_MainWindow):
    
    def __init__(self):
        super(MainWindow, self).__init__()
        self.setupUi(self)
        self.show()
        self.v = self
        self.comboMarca        
        

class Controller:
    
    def __init__(self, ventana):
        self.v = ventana

        # Declarar indice actual
        self.actual = 0    

        # Funciones para obtener los datos de TODO y luego usarlas para rellenar los campos
        self.productos = obtener_productos()
        self.categorias = obtener_categorias()
        self.marcas = obtener_marcas()

        # Botoncicos
        self.v.btnAtras.clicked.connect(self.anterior)
        self.v.btnInicio.clicked.connect(self.irAlInicio)
        self.v.btnSiguiente.clicked.connect(self.siguiente)
        self.v.btnFin.clicked.connect(self.irAlFinal)
        
        # Rellenar los combos con las categorias y marcas
        self.v.comboCategoria.addItems([categoria[1] for categoria in self.categorias])
        self.v.comboMarca.addItems([marca[1] for marca in self.marcas])
        self.ponerDatos()
    
    def ponerDatos(self):
        dato = self.productos[self.actual]
        self.v.editId.setText(str(dato[0]))
        self.v.editProducto.setText(dato[1])
        self.v.editPrecio.setText(
            QLocale().toString(float(dato[2]), "f", 2)
        )
        
        self.v.editVentas.setText(
            QLocale().toString(int(dato[3]))
        )

        # Calcular los campos de importe e importe con el iva 
        importeTotal = dato[2] * dato[3]
        importeIva = importeTotal * 1.21

        self.v.editImporte.setText(
            QLocale().toString(float(importeTotal), "f", 2)
        )

        self.v.editIVA.setText(
            QLocale().toString(float(importeIva), "f", 2)
        )
        
        self.v.comboCategoria.setCurrentIndex(dato[4]-1)
        self.v.comboMarca.setCurrentIndex(dato[5]-1)
        
        self.v.checkWifi.setChecked(dato[6])
        self.v.checkBluetooth.setChecked(dato[7])
        
        self.v.radioNuevo.setChecked(dato[10])
        self.v.radioReacondicionado.setChecked(dato[10])

    def anterior(self):
        if (self.actual > 0):
            self.actual -= 1
            self.ponerDatos()

    def siguiente(self):
        if (self.actual < len(self.productos) - 1):
            self.actual += 1
            self.ponerDatos()

    def irAlInicio(self):
        self.actual = 0
        self.ponerDatos()
        
    def irAlFinal(self):
        self.actual = len(self.productos) - 1
        self.ponerDatos()


