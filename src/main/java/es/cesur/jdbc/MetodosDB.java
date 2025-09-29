package es.cesur.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class MetodosDB {


	public static void mostrarTodosLosPaises() {
		
		Connection conexion = GestorConexiones.conexion("world");
		
		try {
		String sql = "Select Name,Population from country";
		
		
		Statement st = conexion.createStatement();
		ResultSet rs = st.executeQuery(sql);

		while (rs.next()) {
			/* Obtenemos el nombre y la poblacion de cada pais */
			String name = rs.getString("Name");
			int population = rs.getInt("Population");
			/* Lo mostramos por consola */

			System.out.println("Pais: " + name + ", población: " + population);
		}
		/*
		 * Asignamos estos datos a los atributos del objeto cliente instanciado antes
		 */
		rs.close();
		st.close();
		conexion.close();
		}catch(SQLException se) {
		 se.printStackTrace(); 
		}
		
	}
	
	public static void mostrarPaises(char letra) {
		Connection conexion = GestorConexiones.conexion("world");
		try {
			String sql="select Name from country where Name like '"+ letra+"%';";
			Statement st=conexion.createStatement();
			ResultSet rs = st.executeQuery(sql);
			
			System.out.println("Los paises que empiezan por la letra "+letra+" son:");
			
		while(rs.next()) {
			String name = rs.getString("Name");
			
			System.out.println("Pais: " + name);
		}
		rs.close();
		st.close();
		conexion.close();
		}catch(SQLException se) {
			se.printStackTrace();
		}
	}
	
	public static void mostrarDatos() {
		Connection conexion = GestorConexiones.conexion("world");
		
	}

	}
	

