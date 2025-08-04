# SEG-B
Proyecto B de Seguridad - Cifrado PGP

Aplicación cliente-servidor para registrar y recuperar documentos de forma segura. Cada agente contará con sus respectivos almacenes de credenciales (keystore) y de confianza (truststore). El primero almacena los credenciales de cada usuario, y el segundo guarda los certificados necesarios para verificar la autenticación de los usuarios.

## Invocación ##

> javac *.java

> java Cliente keystore_cliente truststore_cliente 1

> java Servidor keystore_servidor servidor truststore_servidor aes

## NOTAS ##
Contraseña para todo tipo de archivos de cliente: cliente

Contraseña para todo tipo de archivos de servidor: servidor

Puerto empleado para la comunicación entre sockets: 9000