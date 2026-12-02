from modelo.conexion import conectar

def obtenerPiezas(self):

        con = conectar()
        
        cursor = con.cursor()
        sql = "SELECT * FROM piezas JOIN tipo ON tipo.Id=piezas.tipo"
        cursor.execute(sql)

        resultados = cursor.fetchall()
        return resultados


def obtenerTipos(self):

        con = conectar()
        
        cursor = con.cursor()
        sql = "SELECT * FROM tipo"
        cursor.execute(sql)

        resultados = cursor.fetchall()
        return resultados
