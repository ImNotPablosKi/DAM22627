from modelo.conexion import conectar

def obtener_productos():

    con = conectar()
    cursor = con.cursor()
    sql="SELECT * FROM productos"
    cursor.execute(sql)
    resultado = cursor.fetchall() 
    return resultado

def obtener_categorias():
    con = conectar()
    cursor = con.cursor()
    sql="SELECT * FROM categorias"
    cursor.execute(sql)
    resultado = cursor.fetchall()
    return resultado

def obtener_marcas():
    con = conectar()
    cursor = con.cursor()
    sql="SELECT * FROM marcas"
    cursor.execute(sql)
    resultado = cursor.fetchall()
    return resultado