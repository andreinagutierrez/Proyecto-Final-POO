package logico;

import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.Socket;

public class FlujoRespaldo extends Thread {
	private Socket socket;

	public FlujoRespaldo(Socket socket) {
		this.socket = socket;
	}
	
	public void run() {
		String respaldo = "respaldo_movistar_" + System.currentTimeMillis() + ".dat";
		
		try {
			DataInputStream entrada = new DataInputStream(new BufferedInputStream(socket.getInputStream()));
			FileOutputStream escritor = new FileOutputStream(respaldo);

			int unByte;
			while ((unByte = entrada.read()) != -1) {
				escritor.write(unByte);
			} 

			System.out.println("Respaldo '" + respaldo + "' guardado exitosamente");
			escritor.close();
			entrada.close();
			socket.close();
		} catch (IOException e) {
			System.out.println("Error al guardar el respaldo: " + e.getMessage());
		}
	}
}
