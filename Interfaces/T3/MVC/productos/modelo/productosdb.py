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

def insertar_producto(nombre, precio, ventas, categoria, marca, wifi, bluetooth, es_nuevo):
    con = conectar()
    cursor = con.cursor()
    
    sql = """
        INSERT INTO productos (Producto, Precio, Ventas, Categoria, Marca, Wifi, Bluetooth, Estado) 
        VALUES (%s, %s, %s, %s, %s, %s, %s, %s)
    """

    datos = (nombre, precio, ventas, categoria, marca, wifi, bluetooth, es_nuevo)
    cursor.execute(sql, datos)
    con.commit()
    
    cursor.close()
    con.close()
