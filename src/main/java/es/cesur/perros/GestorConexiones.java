package es.cesur.perros;

	import java.sql.Connection;
	import java.sql.DriverManager;
	import java.sql.SQLException;
	import java.sql.Statement;

	public class GestorConexiones {
		

		static String driver = "org.mariadb.jdbc.Driver";
		static String url = "jdbc:mariadb://localhost:3306/";
		static String usuario = "root";
		static String clave = "Triana";
		static String bd = "perros";
		
		public static Connection conexion(String bd) {
			Connection conexion = null;
			try {
			// Cargamos el Driver
			Class.forName(driver);
			// Abir la conexión
			conexion = DriverManager.getConnection(url + bd, usuario,
			clave);
			System.out.println("Conexión a la BD " + bd + " realizada correctamente.");
			} catch (SQLException se) {
			// Errores del JDBC
			se.printStackTrace();
			} catch (ClassNotFoundException e) {
			// Captura error para Class.forName
			e.printStackTrace();
			}
			return conexion;
			}
	}
		
		
}
