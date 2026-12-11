# -*- coding: utf-8 -*-

################################################################################
## Form generated from reading UI file 'carreras.ui'
##
## Created by: Qt User Interface Compiler version 6.12.0
##
## WARNING! All changes made in this file will be lost when recompiling UI file!
################################################################################

from PySide6.QtCore import (QCoreApplication, QDate, QDateTime, QLocale,
    QMetaObject, QObject, QPoint, QRect,
    QSize, QTime, QUrl, Qt)
from PySide6.QtGui import (QBrush, QColor, QConicalGradient, QCursor,
    QFont, QFontDatabase, QGradient, QIcon,
    QImage, QKeySequence, QLinearGradient, QPainter,
    QPalette, QPixmap, QRadialGradient, QTransform)
from PySide6.QtWidgets import (QApplication, QDateEdit, QHBoxLayout, QLabel,
    QLineEdit, QMainWindow, QMenuBar, QPushButton,
    QSizePolicy, QStatusBar, QVBoxLayout, QWidget)

class Ui_MainWindow(object):
    def setupUi(self, MainWindow):
        if not MainWindow.objectName():
            MainWindow.setObjectName(u"MainWindow")
        MainWindow.resize(433, 368)
        self.centralwidget = QWidget(MainWindow)
        self.centralwidget.setObjectName(u"centralwidget")
        self.layoutWidget = QWidget(self.centralwidget)
        self.layoutWidget.setObjectName(u"layoutWidget")
        self.layoutWidget.setGeometry(QRect(20, 210, 391, 31))
        self.horizontalLayout_10 = QHBoxLayout(self.layoutWidget)
        self.horizontalLayout_10.setObjectName(u"horizontalLayout_10")
        self.horizontalLayout_10.setContentsMargins(0, 0, 0, 0)
        self.btnInicio = QPushButton(self.layoutWidget)
        self.btnInicio.setObjectName(u"btnInicio")

        self.horizontalLayout_10.addWidget(self.btnInicio)

        self.btnAtras = QPushButton(self.layoutWidget)
        self.btnAtras.setObjectName(u"btnAtras")

        self.horizontalLayout_10.addWidget(self.btnAtras)

        self.btnSiguiente = QPushButton(self.layoutWidget)
        self.btnSiguiente.setObjectName(u"btnSiguiente")

        self.horizontalLayout_10.addWidget(self.btnSiguiente)

        self.btnFin = QPushButton(self.layoutWidget)
        self.btnFin.setObjectName(u"btnFin")

        self.horizontalLayout_10.addWidget(self.btnFin)

        self.layoutWidget_2 = QWidget(self.centralwidget)
        self.layoutWidget_2.setObjectName(u"layoutWidget_2")
        self.layoutWidget_2.setGeometry(QRect(20, 250, 391, 31))
        self.horizontalLayout_12 = QHBoxLayout(self.layoutWidget_2)
        self.horizontalLayout_12.setObjectName(u"horizontalLayout_12")
        self.horizontalLayout_12.setContentsMargins(0, 0, 0, 0)
        self.btnAgregar = QPushButton(self.layoutWidget_2)
        self.btnAgregar.setObjectName(u"btnAgregar")

        self.horizontalLayout_12.addWidget(self.btnAgregar)

        self.btnGuardar = QPushButton(self.layoutWidget_2)
        self.btnGuardar.setObjectName(u"btnGuardar")

        self.horizontalLayout_12.addWidget(self.btnGuardar)

        self.widget = QWidget(self.centralwidget)
        self.widget.setObjectName(u"widget")
        self.widget.setGeometry(QRect(20, 20, 391, 181))
        self.verticalLayout = QVBoxLayout(self.widget)
        self.verticalLayout.setObjectName(u"verticalLayout")
        self.verticalLayout.setContentsMargins(0, 0, 0, 0)
        self.horizontalLayout = QHBoxLayout()
        self.horizontalLayout.setObjectName(u"horizontalLayout")
        self.label = QLabel(self.widget)
        self.label.setObjectName(u"label")

        self.horizontalLayout.addWidget(self.label)

        self.editId = QLineEdit(self.widget)
        self.editId.setObjectName(u"editId")

        self.horizontalLayout.addWidget(self.editId)


        self.verticalLayout.addLayout(self.horizontalLayout)

        self.horizontalLayout_2 = QHBoxLayout()
        self.horizontalLayout_2.setObjectName(u"horizontalLayout_2")
        self.label_2 = QLabel(self.widget)
        self.label_2.setObjectName(u"label_2")

        self.horizontalLayout_2.addWidget(self.label_2)

        self.editCarrera = QLineEdit(self.widget)
        self.editCarrera.setObjectName(u"editCarrera")

        self.horizontalLayout_2.addWidget(self.editCarrera)


        self.verticalLayout.addLayout(self.horizontalLayout_2)

        self.horizontalLayout_3 = QHBoxLayout()
        self.horizontalLayout_3.setObjectName(u"horizontalLayout_3")
        self.label_3 = QLabel(self.widget)
        self.label_3.setObjectName(u"label_3")

        self.horizontalLayout_3.addWidget(self.label_3)

        self.editDistancia = QLineEdit(self.widget)
        self.editDistancia.setObjectName(u"editDistancia")

        self.horizontalLayout_3.addWidget(self.editDistancia)


        self.verticalLayout.addLayout(self.horizontalLayout_3)

        self.horizontalLayout_4 = QHBoxLayout()
        self.horizontalLayout_4.setObjectName(u"horizontalLayout_4")
        self.label_4 = QLabel(self.widget)
        self.label_4.setObjectName(u"label_4")

        self.horizontalLayout_4.addWidget(self.label_4)

        self.dateEditFecha = QDateEdit(self.widget)
        self.dateEditFecha.setObjectName(u"dateEditFecha")

        self.horizontalLayout_4.addWidget(self.dateEditFecha)


        self.verticalLayout.addLayout(self.horizontalLayout_4)

        self.horizontalLayout_5 = QHBoxLayout()
        self.horizontalLayout_5.setObjectName(u"horizontalLayout_5")
        self.label_5 = QLabel(self.widget)
        self.label_5.setObjectName(u"label_5")

        self.horizontalLayout_5.addWidget(self.label_5)

        self.editImporte = QLineEdit(self.widget)
        self.editImporte.setObjectName(u"editImporte")

        self.horizontalLayout_5.addWidget(self.editImporte)


        self.verticalLayout.addLayout(self.horizontalLayout_5)

        MainWindow.setCentralWidget(self.centralwidget)
        self.menubar = QMenuBar(MainWindow)
        self.menubar.setObjectName(u"menubar")
        self.menubar.setGeometry(QRect(0, 0, 433, 33))
        MainWindow.setMenuBar(self.menubar)
        self.statusbar = QStatusBar(MainWindow)
        self.statusbar.setObjectName(u"statusbar")
        MainWindow.setStatusBar(self.statusbar)

        self.retranslateUi(MainWindow)

        QMetaObject.connectSlotsByName(MainWindow)
    # setupUi

    def retranslateUi(self, MainWindow):
        MainWindow.setWindowTitle(QCoreApplication.translate("MainWindow", u"MainWindow", None))
        self.btnInicio.setText(QCoreApplication.translate("MainWindow", u"<<", None))
        self.btnAtras.setText(QCoreApplication.translate("MainWindow", u"<", None))
        self.btnSiguiente.setText(QCoreApplication.translate("MainWindow", u">", None))
        self.btnFin.setText(QCoreApplication.translate("MainWindow", u">>", None))
        self.btnAgregar.setText(QCoreApplication.translate("MainWindow", u"Insertar nuevo registro", None))
        self.btnGuardar.setText(QCoreApplication.translate("MainWindow", u"Guardar", None))
        self.label.setText(QCoreApplication.translate("MainWindow", u"Id:", None))
        self.label_2.setText(QCoreApplication.translate("MainWindow", u"Carrera:", None))
        self.label_3.setText(QCoreApplication.translate("MainWindow", u"Distanicia:", None))
        self.label_4.setText(QCoreApplication.translate("MainWindow", u"Fecha:", None))
        self.label_5.setText(QCoreApplication.translate("MainWindow", u"Importe:", None))
    # retranslateUi

