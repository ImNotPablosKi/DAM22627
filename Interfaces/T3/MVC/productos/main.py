from PyQt6.QtWidgets import QApplication
from PyQt6.QtCore import QLocale
from vista.ventana import MainWindow
from controlador.productos_controlador_v2 import Controller

app = QApplication([])
QLocale.setDefault(QLocale(QLocale.Language.Spanish, QLocale.Country.Spain)) # Establecer el locale en España!! RAAAAAHH
ventana = MainWindow()
controlador = Controller(ventana)
ventana.show()
app.exec()