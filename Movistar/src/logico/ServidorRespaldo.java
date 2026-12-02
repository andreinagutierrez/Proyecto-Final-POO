package logico;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class ServidorRespaldo {
	public static void main(String[] argumentos) {
		int puerto = 7000;
		boolean encendido = true;
		ServerSocket socket = null;

		try {
			socket = new ServerSocket(puerto);
			System.out.println("Servidor Respaldo de Movistar escuchando en puerto " + puerto + "...");

			while (encendido) {
				Socket cliente = socket.accept();
				System.out.println("Conexión establecida desde: " + cliente.getInetAddress());

				FlujoRespaldo hilo = new FlujoRespaldo(cliente);
				hilo.start();
			}
		} catch (IOException e) {
			System.out.println("Ocurrió un error en el servidor: " + e.getMessage());
		}
	}
} 