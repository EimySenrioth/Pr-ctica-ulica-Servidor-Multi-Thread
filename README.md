# Java TCP Sockets: De Mono-usuario a Multi-hilo

Este repositorio contiene una serie de prácticas diseñadas para entender la comunicación cliente-servidor mediante el protocolo TCP/IP en Java. Incluye desde implementaciones básicas hasta servidores concurrentes capaces de manejar múltiples conexiones simultáneas.

---

## Requisitos Previos

Para ejecutar estos proyectos, necesitarás:
* **Java JDK** (versión 8 o superior).
* Un cliente **Telnet** (disponible por defecto en la mayoría de sistemas operativos, aunque en Windows debe habilitarse manualmente).
* El puerto **9090** libre en tu máquina local.

---

## Instalación y Preparación

1. **Clona este repositorio:**
   ```bash
   git clone https://github.com/tu-usuario/nombre-del-repo.git
   cd nombre-del-repo
   ```

2. **Asegúrate de estar en la raíz del proyecto:**
   Todos los comandos de compilación y ejecución presentados abajo asumen que tu terminal está situada en la carpeta principal del repositorio.

---

## Guía de Uso

### 1. Servidor Mono-Usuario
*   **Carpeta:** `tcp/`
*   **Función:** Atiende a un único cliente y se cierra tras recibir el primer mensaje.
*   **Comandos:**
    ```bash
    javac tcp/ServerMonoUser_3.java
    java tcp.ServerMonoUser_3
    ```

### 2. Servidor Multi-Usuario (Secuencial)
*   **Carpeta:** `tcppractica2/`
*   **Función:** Atiende a múltiples clientes de forma infinita, pero de uno en uno.
*   **Comandos:**
    ```bash
    javac tcppractica2/tcp/MultiUserServer_4.java
    java tcppractica2.tcp.MultiUserServer_4
    ```

### 3. Servidor Multi-Hilo (Concurrente)
*   **Carpeta:** `tcppractica2_1/`
*   **Función:** Utiliza hilos independientes (`Thread`) para atender a múltiples clientes al mismo tiempo sin esperas.
*   **Comandos:**
    ```bash
    javac tcppractica2_1/tcp/*.java
    java tcppractica2_1.tcp.MultiThrededServer_5
    ```

---

## Cómo Probar (Cliente Telnet)

Con el servidor de tu elección ejecutándose, abre una nueva terminal y conéctate:

```bash
telnet localhost 9090
```

Escribe un mensaje y presiona **Enter** para enviarlo al servidor.

---

## Estructura de Paquetes

El proyecto utiliza una estructura de carpetas que respeta las convenciones de paquetes de Java para facilitar la organización:

* `tcp`: Paquete para la práctica inicial.
* `tcppractica2.tcp`: Paquete para el servidor secuencial.
* `tcppractica2_1.tcp`: Paquete para la implementación multi-hilo.

