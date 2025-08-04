import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.Socket;
import java.security.InvalidKeyException;
import java.security.KeyStore;
import java.security.KeyStore.PrivateKeyEntry;
import java.security.KeyStoreException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Principal;
import java.security.PrivateKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.UnrecoverableEntryException;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Scanner;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.CipherOutputStream;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import javax.net.ServerSocketFactory;
import javax.net.ssl.KeyManager;
import javax.net.ssl.KeyManagerFactory;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLServerSocket;
import javax.net.ssl.SSLServerSocketFactory;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import java.util.Calendar;
import java.text.SimpleDateFormat;
import java.text.DateFormat;
import javax.crypto.SecretKey;
import java.security.Key;
import java.security.KeyStore;
import java.security.KeyStore.PrivateKeyEntry;
import java.security.KeyStoreException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.nio.ByteBuffer;
import java.util.Date;

// INVOCACIÓN: java  Cliente  keyStoreFile  truststoreFile

public class Cliente extends Thread {

    protected Socket Socket;
    protected static DataOutputStream out;
    protected static DataInputStream in;
    private int id;
    private static Scanner teclado = new Scanner(new InputStreamReader(System.in));

    public Cliente(int id) {
        this.id = id;
    }

    /////////////////////////////////////////////////////

    public static String idUsuario = "";
    public static String KeyStoreFile = "";
    public static String TrustStoreFile = "";
    public static String contrasenhaKeyStore = "cliente";
    public static String contrasenhaTrustStore = "cliente";
    public static final String algoritmoCifrado = "RSA";
    public static SSLSocket socket;
    private static String Storepath = "AlmacenNuevo/";
    public static KeyStore KeyStore, TrustStore;

    public static void main(String[] args) {

        int seleccion = 0;
        int numero_suite = 0;
        boolean exit = false;

        SSLSocketFactory socket_factorySSL = null;
        SSLContext context;
        KeyManagerFactory keymanagerfactory;
        ServerSocketFactory ServerFactory = null;
        SSLServerSocket ServerSocket;
        SSLContext Context;
        String[] cipherSuites = null;
        String[] suitesValidas = null;
        HashMap<Integer, String> cipher_suites_map = new HashMap<Integer, String>();

        if (args.length == 3) {

            KeyStoreFile = args[0].trim();
            TrustStoreFile = args[1].trim();
            idUsuario = args[2].trim();

        } else {
            System.out.println("Argumentos incorrectos. Cerrando aplicación...");
            System.exit(1);
        }

        Scanner EntradaTeclado = new Scanner(System.in);

        System.setProperty("javax.net.ssl.keyStore", Storepath + KeyStoreFile);
        System.setProperty("javax.net.ssl.trustStore", Storepath + TrustStoreFile);

        System.out.print("Introduzca la password del keystore: ");
        contrasenhaKeyStore = EntradaTeclado.nextLine();

        System.setProperty("javax.net.ssl.keyStoreType", "JCEKS");
        System.setProperty("javax.net.ssl.keyStorePassword", contrasenhaKeyStore);

        System.out.print("Introduzca la password del truststore: ");
        contrasenhaTrustStore = EntradaTeclado.nextLine();

        System.setProperty("javax.net.ssl.trustStoreType", "JCEKS");
        System.setProperty("javax.net.ssl.trustStorePassword", contrasenhaTrustStore);

        try {

            context = SSLContext.getInstance("TLS");
            keymanagerfactory = KeyManagerFactory.getInstance("SunX509");
            KeyStore = KeyStore.getInstance("JCEKS");
            KeyStore.load(new FileInputStream(Storepath + KeyStoreFile), contrasenhaKeyStore.toCharArray());
            keymanagerfactory.init(KeyStore, contrasenhaKeyStore.toCharArray());

            TrustManagerFactory tmf = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
            TrustStore = KeyStore.getInstance("JCEKS");
            TrustStore.load(new FileInputStream(Storepath + TrustStoreFile), contrasenhaTrustStore.toCharArray());
            tmf.init(TrustStore);
            context.init(keymanagerfactory.getKeyManagers(), tmf.getTrustManagers(), null);
            socket_factorySSL = context.getSocketFactory();

            socket = (SSLSocket) socket_factorySSL.createSocket("localhost", 9000);
            cipherSuites = socket_factorySSL.getDefaultCipherSuites();
            socket.setEnabledCipherSuites(cipherSuites);
            for (int i = 0; i < cipherSuites.length; i++)
                System.out.println("\t - " + cipherSuites[i]);

            try {
                System.out.println("\nComienzo SSL Handshake");
                socket.startHandshake();
                System.out.println("Fin SSL Handshake");
            } catch (Exception ex) {
                ex.printStackTrace();
                System.out.println("Error en el handshake - Cerrando programa...");
                System.exit(1);
            }

            System.out.println("Canal SSL con autenticación de cliente y servidor (two-way) finalizado con éxito!!");
            System.out.println("Hola usuario!");

            in = new DataInputStream(socket.getInputStream());
            out = new DataOutputStream(socket.getOutputStream());
			
            while(!exit) {
            	
             System.out.println("Elija una de las opciones:");
             System.out.println("\t1) Registrar documento");
             System.out.println("\t2) Listar documentos");
             System.out.println("\t3) Recuperar documento");
             System.out.println("\t4) Salir");
             System.out.print("Opción introducida: ");
             seleccion = EntradaTeclado.nextInt();
             System.out.println("\n");
             
             switch (seleccion) {
             
             case 1:
            	 //Registrar_Documento();
            	 break;
             case 2:
            	 //Listar_Documento();
            	 break;
             case 3:
            	 //Recuperar_Documento();
            	 break;
             case 4:
            	 out.writeUTF("4");
            	 System.out.println("Cerrando programa...");
            	 exit = true;
            	 break;
             default:
            	 System.out.println("Opción incorrecta");
            	 break;             
             }
           }

        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("EXCEPCION - Cerrando programa...");
            System.exit(1);
        }
    }
}