//package Ej;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.net.Socket;
import java.security.Key;
import java.security.KeyStore;
import java.security.KeyStore.PrivateKeyEntry;
import java.security.KeyStoreException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.Signature;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.Arrays;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.util.GregorianCalendar;
import java.nio.ByteBuffer;
import java.security.*;
import javax.crypto.*;
import javax.crypto.spec.*;

public class SocketHilo extends Thread {

	private Socket socket;
	private int idSessio;
	public static KeyStore KeyStore, TrustStore;
	public static BufferedReader buffin;
	public static PrintWriter buffout;
	public static DataInputStream in;
	public static DataOutputStream out;

	public SocketHilo(Socket socket, int id) {

		this.socket = socket;
		this.idSessio = id;

		try {

			buffin = new BufferedReader(new InputStreamReader(socket.getInputStream()));
			buffout = new PrintWriter(new BufferedWriter(new OutputStreamWriter(socket.getOutputStream())));

			out = new DataOutputStream(socket.getOutputStream());
			in = new DataInputStream(new BufferedInputStream(socket.getInputStream()));

		} catch (IOException ex) {

			Logger.getLogger(SocketHilo.class.getName()).log(Level.SEVERE, null, ex);

		}
	}

	public void desconectar() {

		try {
			socket.close();
		} catch (IOException ex) {
			Logger.getLogger(SocketHilo.class.getName()).log(Level.SEVERE, null, ex);
		}

		return;

	}


	public void run() {

		boolean exit = false;

		try {

			while (!exit) {

				String seleccion = in.readUTF();

				switch (seleccion) {

					case "1":
						//Registrar_Documento();
						System.out.println("HAS SELECCIONADO: REGISTRAR UN DOCUMENTO");
						break;

					case "2":
						//Listar_Documentos();
						System.out.println("HAS SELECCIONADO: LISTAR DOCUMENTOS");
						break;

					case "3":
						//Recuperar_Documento();
						System.out.println("HAS SELECCIONADO: RECUPERAR UN DOCUMENTO");
						break;

					case "4":
						System.out.println("HAS SELECCIONADO: SALIR");
						System.out.println("Cerrando hilo " + idSessio + " ...");
						exit = true;
						desconectar();
						break;

					default:
						out.writeUTF("Error en la selección de opciones");
						break;

				}
			}

		} catch (IOException ex) {
			Logger.getLogger(SocketHilo.class.getName()).log(Level.SEVERE, null, ex);

		} catch (NumberFormatException e) {
			e.printStackTrace();

		} catch (Exception e) {
			e.printStackTrace();

		}

		return;
	}

	public void Registrar_Documento(){
		
//	BufferedInputStream bissocket = new BufferedInputStream(socket.getInputStream());
	String nombreDoc,tipoConfidencialidad,idUsuario;
	int bytes_recbididos,tamanho_archivo, idrexistro;

	//Inicio todo
	File arquivo = null;
	idrexistro = Servidor.IDRegistro;
	Servidor.IDRegistro+=1;

	nombreDoc= in.readUTF();
	idUsuario = in.readUTF();
	tipoConfidencialidad = in.readUTF();
	out.println("Nome= "+nombreDoc+"\nidUsuario= "+idUsuario+"\Confidencialidade= "+tipoConfidencialidad);

//	tamanho_archivo =in.readInt();

	if (tipoConfidencialidad.equals("publico")){
	//arquivo = new File(Servidor.path+"Arquivo"+Servidor.IDRegistro+".txt");
	arquivo = new File(Servidor.path+Servidor.IDRegistro+" -Arquivo"+".txt");
	FileOutputStream outArquivo = new FileOutputStream(arquivo);

	KeyStore = KeyStore.getInstance("JCEKS");
	KeyStore.load(new FileInputStream(Servidor.StorePath + Servidor.KeyStoreFile), Servidor.ContrasenhaKeyStore.toCharArray());

	tamanho_archivo =in.readInt();
	out.println("Tamaño do arquivo= "+tamanho_archivo);
	byte[] arrayaux1 = new byte[tamanho_archivo];

	while(tamanho_archivo>0){
	in.read(arrayaux1);
	outArquivo.write(arrayaux1,0,arrayaux1.length);

	tamanho_archivo-=tamanho_archivo;			//Para facelo todo de unha
	}
	out.println("FIN DE REXISTRO EN PÚBLICO");
	}
	
	if (tipoConfidencialidad.equals("privado")){

		byte[] byte_leidos =new byte [128]


	KeyStore = 	KeyStore.getInstance("JCEKS");
	KeyStore.load(new FileInputStream(Servidor.StorePath + Servidor.KeyStoreFile), Servidor.ContrasenhaKeyStore.toCharArray());
	//Sacamos entrada da clave privada
	PrivateKeyEntry privateKeyEntry = (PrivateKeyEntry)KeyStore.getEntry("Servidor", new KeyStore.PasswordProtection(Servidor.ContrasenhaKeyStore.toCharArray()));
	PrivateKey pk = privateKeyEntry.getPrivateKey();

	}
	out.println("Documento rexistrado con ID" + idUsuario);
	return;
	}




	}	


}
