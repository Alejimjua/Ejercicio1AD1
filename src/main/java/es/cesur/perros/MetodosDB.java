package es.cesur.perros;

import java.sql.*;

public class MetodosDB {
	
	public static void crearTablaPerros() {
		
		Connection conexion = GestorConexiones.conexion("ad");
		Statement st;
		
		try {
			String sentencia="Create table if not exists perros(id INT PRIMARY KEY,raza VARCHAR(10),tamano INT , edad INT,color VARCHAR(10))";
		
			st.executeUpdate(sentencia);
			
		
		
	}

}
