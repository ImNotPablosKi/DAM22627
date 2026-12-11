from modelo.productosdb import (
    obtener_productos,
    obtener_marcas,
    obtener_categorias,
    insertar_producto
)

from vista.ventana_ui import Ui_MainWindow
from PyQt6.QtCore import QLocale
from PyQt6.QtWidgets import QMainWindow, QMessageBox, QRadioButton, QButtonGroup
from PyQt6.QtGui import QDoubleValidator, QIntValidator


class MainWindow(QMainWindow, Ui_MainWindow):
    def __init__(self):
        super(MainWindow, self).__init__()
        self.setupUi(self)
        self.show()


class Controller:
    def __init__(self, ventana):
        self.v = ventana
        self.actual = 0

        # Validadores para campos numéricos
        self.v.editPrecio.setValidator(QDoubleValidator(0.01, 99999.99, 2))
        self.v.editVentas.setValidator(QIntValidator(0, 999999))

        # Deshabilitar campos automáticos o calculados
        self.v.editId.setEnabled(False)
        self.v.editImporte.setEnabled(False)
        self.v.editIVA.setEnabled(False)

        # Obtener datos de la BBDD
        self.productos = obtener_productos()
        self.categorias = obtener_categorias()
        self.marcas = obtener_marcas()

        # Conectar botones de navegación
        self.v.btnAtras.clicked.connect(self.anterior)
        self.v.btnInicio.clicked.connect(self.irAlInicio)
        self.v.btnSiguiente.clicked.connect(self.siguiente)
        self.v.btnFin.clicked.connect(self.irAlFinal)

        # Conectar botones de nuevo y guardar
        self.v.btnAgregar.clicked.connect(self.limpiarCampos)
        self.v.btnGuardar.clicked.connect(self.guardarRegistro)

        # Rellenar combos guardando el texto visible y el ID interno
        for categoria in self.categorias:
            self.v.comboCategoria.addItem(categoria[1], categoria[0])

        for marca in self.marcas:
            self.v.comboMarca.addItem(marca[1], marca[0])

        if self.productos:
            self.ponerDatos()
        else:
            self.limpiarCampos()

    def ponerDatos(self):
        dato = self.productos[self.actual]
        self.v.editId.setText(str(dato[0]))
        self.v.editProducto.setText(dato[1])
        self.v.editPrecio.setText(QLocale().toString(float(dato[2]), "f", 2))
        self.v.editVentas.setText(QLocale().toString(int(dato[3])))

        # Calcular importe e IVA
        importeTotal = dato[2] * dato[3]
        importeIva = importeTotal * 1.21

        self.v.editImporte.setText(QLocale().toString(float(importeTotal), "f", 2))
        self.v.editIVA.setText(QLocale().toString(float(importeIva), "f", 2))

        # Posicionar combos buscando por su ID real
        self.v.comboCategoria.setCurrentIndex(self.v.comboCategoria.findData(dato[4]))
        self.v.comboMarca.setCurrentIndex(self.v.comboMarca.findData(dato[5]))

        # Checkboxes (bool)
        self.v.checkWifi.setChecked(bool(dato[6]))
        self.v.checkBluetooth.setChecked(bool(dato[7]))

        # RadioButtons, 1 para Nuevo y 0 para Reacondicionado)
        self.v.radioNuevo.setChecked(bool(dato[10]))
        self.v.radioReacondicionado.setChecked(not bool(dato[10]))

    def anterior(self):
        if self.actual > 0:
            self.actual -= 1
            self.ponerDatos()

    def siguiente(self):
        if self.productos and self.actual < len(self.productos) - 1:
            self.actual += 1
            self.ponerDatos()

    def irAlInicio(self):
        if self.productos:
            self.actual = 0
            self.ponerDatos()

    def irAlFinal(self):
        if self.productos:
            self.actual = len(self.productos) - 1
            self.ponerDatos()

    def limpiarCampos(self):
        # Busca el ID más alto de toda la lista en lugar de mirar solo el último
        siguiente_id = max(p[0] for p in self.productos) + 1 if self.productos else 1

        self.v.editId.setText(str(siguiente_id))
        self.v.editProducto.clear()
        self.v.editPrecio.clear()
        self.v.editVentas.clear()
        self.v.editImporte.clear()
        self.v.editIVA.clear()

        self.v.comboCategoria.setCurrentIndex(-1)
        self.v.comboMarca.setCurrentIndex(-1)

        self.v.checkWifi.setChecked(False)
        self.v.checkBluetooth.setChecked(False)

        # Quitamos la exclusividad al grupo primero, desmarcamos los radios, y la volvemos a activar
        self.v.buttonGroup.setExclusive(False)
        self.v.radioNuevo.setChecked(False)
        self.v.radioReacondicionado.setChecked(False)
        self.v.buttonGroup.setExclusive(True)

    def guardarRegistro(self):
        nombre = self.v.editProducto.text().strip()
        if not nombre:
            QMessageBox.warning(self.v, "AVISO", "El nombre del producto no puede estar vacío")
            return

        if self.v.editPrecio.hasAcceptableInput():
            precio = float(self.v.editPrecio.text().replace(".", "").replace(",", "."))
        else:
            QMessageBox.warning(self.v, "AVISO", "Precio fuera de los límites o formato incorrecto")
            return

        if self.v.editVentas.hasAcceptableInput():
            # Quitamos posibles puntos de miles antes de convertir a entero
            ventas = int(self.v.editVentas.text().replace(".", ""))
        else:
            QMessageBox.warning(self.v, "AVISO", "Ventas fuera de los límites")
            return

        categoria = self.v.comboCategoria.currentData()
        marca = self.v.comboMarca.currentData()

        if categoria is None or marca is None:
            QMessageBox.warning(self.v, "AVISO", "Debes seleccionar una categoría y una marca")
            return

        # Recoger estados booleanos (1/0 o True/False según espere tu BBDD)
        wifi = int(self.v.checkWifi.isChecked())
        bluetooth = int(self.v.checkBluetooth.isChecked())
        es_nuevo = int(self.v.radioNuevo.isChecked())

        # Insertar en la base de datos
        insertar_producto(nombre, precio, ventas, categoria, marca, wifi, bluetooth, es_nuevo)

        # Recargar lista y mostrar el último registro añadido
        self.productos = obtener_productos()
        self.irAlFinal()
