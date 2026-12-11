# -*- coding: utf-8 -*-

################################################################################
## Form generated from reading UI file 'ventana_principal.ui'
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
from PySide6.QtWidgets import (QApplication, QHBoxLayout, QMainWindow, QMenuBar,
    QPushButton, QSizePolicy, QStatusBar, QVBoxLayout,
    QWidget)

class Ui_MainWindow(object):
    def setupUi(self, MainWindow):
        if not MainWindow.objectName():
            MainWindow.setObjectName(u"MainWindow")
        MainWindow.resize(420, 174)
        self.centralwidget = QWidget(MainWindow)
        self.centralwidget.setObjectName(u"centralwidget")
        self.widget = QWidget(self.centralwidget)
        self.widget.setObjectName(u"widget")
        self.widget.setGeometry(QRect(20, 20, 371, 81))
        self.verticalLayout = QVBoxLayout(self.widget)
        self.verticalLayout.setObjectName(u"verticalLayout")
        self.verticalLayout.setContentsMargins(0, 0, 0, 0)
        self.horizontalLayout = QHBoxLayout()
        self.horizontalLayout.setObjectName(u"horizontalLayout")
        self.btnCarreras = QPushButton(self.widget)
        self.btnCarreras.setObjectName(u"btnCarreras")

        self.horizontalLayout.addWidget(self.btnCarreras)

        self.btnClubes = QPushButton(self.widget)
        self.btnClubes.setObjectName(u"btnClubes")

        self.horizontalLayout.addWidget(self.btnClubes)

        self.btnCorredores = QPushButton(self.widget)
        self.btnCorredores.setObjectName(u"btnCorredores")

        self.horizontalLayout.addWidget(self.btnCorredores)

        self.btnInscripciones = QPushButton(self.widget)
        self.btnInscripciones.setObjectName(u"btnInscripciones")

        self.horizontalLayout.addWidget(self.btnInscripciones)


        self.verticalLayout.addLayout(self.horizontalLayout)

        self.btnSalir = QPushButton(self.widget)
        self.btnSalir.setObjectName(u"btnSalir")

        self.verticalLayout.addWidget(self.btnSalir)

        MainWindow.setCentralWidget(self.centralwidget)
        self.menubar = QMenuBar(MainWindow)
        self.menubar.setObjectName(u"menubar")
        self.menubar.setGeometry(QRect(0, 0, 420, 33))
        MainWindow.setMenuBar(self.menubar)
        self.statusbar = QStatusBar(MainWindow)
        self.statusbar.setObjectName(u"statusbar")
        MainWindow.setStatusBar(self.statusbar)

        self.retranslateUi(MainWindow)

        QMetaObject.connectSlotsByName(MainWindow)
    # setupUi

    def retranslateUi(self, MainWindow):
        MainWindow.setWindowTitle(QCoreApplication.translate("MainWindow", u"MainWindow", None))
        self.btnCarreras.setText(QCoreApplication.translate("MainWindow", u"Carreras", None))
        self.btnClubes.setText(QCoreApplication.translate("MainWindow", u"Clubes", None))
        self.btnCorredores.setText(QCoreApplication.translate("MainWindow", u"Corredores", None))
        self.btnInscripciones.setText(QCoreApplication.translate("MainWindow", u"Inscripciones", None))
        self.btnSalir.setText(QCoreApplication.translate("MainWindow", u"Salir", None))
    # retranslateUi

