# Chatty-Sockets - Sistema de Chat con Java Sockets y Hilos

Sistema de chat en tiempo real implementado en Java usando sockets y programación multihilo.

## Características

- **Servidor multiclient**: Soporta múltiples clientes conectados simultáneamente
- **Mensajería en tiempo real**: Los mensajes se difunden a todos los clientes conectados
- **Hilos independientes**: Cada cliente se maneja en un hilo separado
- **Nombres de usuario**: Cada cliente tiene un nombre único
- **Notificaciones**: Avisa cuando usuarios se conectan o desconectan

## Componentes

### Servidor.java
- Acepta conexiones de múltiples clientes en el puerto 5000
- Crea un hilo separado (`ManejadorCliente`) para cada cliente conectado
- Difunde mensajes de un cliente a todos los demás
- Gestiona la lista de clientes conectados de forma sincronizada

### Cliente.java
- Se conecta al servidor en localhost:5000
- Usa un hilo separado (`ReceptorMensajes`) para recibir mensajes
- El hilo principal se encarga de enviar mensajes escritos por el usuario

## Cómo ejecutar

### 1. Compilar los archivos
```bash
cd src
javac Servidor.java Cliente.java
```

### 2. Iniciar el servidor
```bash
java Servidor
```

Deberías ver:
```
=== SERVIDOR DE CHAT ===
Esperando conexiones en el puerto 5000...
```

### 3. Iniciar clientes (en ventanas separadas)
```bash
java Cliente
```

Puedes abrir múltiples ventanas de terminal y ejecutar el cliente en cada una para simular varios usuarios.

## Uso del Chat

1. Al conectarte, el servidor te pedirá un nombre de usuario
2. Escribe tu nombre y presiona Enter
3. Verás un mensaje de bienvenida
4. Escribe mensajes y presiona Enter para enviarlos
5. Los mensajes de otros usuarios aparecerán automáticamente
6. Escribe "salir" para desconectarte del chat

## Ejemplo de uso

**Cliente 1:**
```
=== CLIENTE DE CHAT ===
Conectando al servidor...

Conectado al servidor!

Bienvenido al chat! Por favor, ingresa tu nombre:
Juan
Te has conectado al chat como: Juan
Escribe tus mensajes (escribe 'salir' para desconectarte):
Hola a todos!
>>> María se ha unido al chat
María: Hola Juan!
```

**Cliente 2:**
```
=== CLIENTE DE CHAT ===
Conectando al servidor...

Conectado al servidor!

Bienvenido al chat! Por favor, ingresa tu nombre:
María
Te has conectado al chat como: María
Escribe tus mensajes (escribe 'salir' para desconectarte):
Juan: Hola a todos!
Hola Juan!
```

## Arquitectura Técnica

### Servidor
- **ServerSocket**: Escucha en el puerto 5000
- **Lista sincronizada**: Mantiene todos los clientes conectados
- **ManejadorCliente (Runnable)**: Hilo que gestiona cada conexión cliente
- **Métodos sincronizados**: `difundirMensaje()` y `eliminarCliente()` para thread-safety

### Cliente
- **Socket**: Conexión al servidor
- **Dos hilos**:
  - Hilo principal: Lee del teclado y envía al servidor
  - Hilo receptor: Recibe mensajes del servidor y los muestra

## Notas técnicas

- Puerto predeterminado: 5000
- Host predeterminado: localhost
- Codificación: UTF-8 (InputStreamReader por defecto)
- Cierre automático de recursos con try-with-resources
