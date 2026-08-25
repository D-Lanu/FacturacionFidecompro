# Sistema de Facturación Fidecompro

Proyecto final desarrollado para el curso de Programación Cliente / Servidor.

## Descripción

Fidecompro es un sistema de facturación desarrollado en Java que permite administrar clientes, productos, inventario, usuarios y facturas.

El proyecto implementa una arquitectura Cliente-Servidor mediante Sockets y utiliza Apache Derby para la persistencia de la información.

## Funcionalidades

- Inicio de sesión.
- Roles de Administrador y usuario Normal.
- Control de permisos según el rol.
- Registro, consulta, modificación y eliminación de clientes.
- Registro, consulta, modificación y eliminación de productos.
- Consulta de inventario.
- Registro y administración de usuarios.
- Generación de facturas.
- Cálculo automático de subtotal, impuesto y total.
- Validación de disponibilidad de productos.
- Actualización automática del inventario después de una venta.
- Generación de archivo físico de factura.
- Consulta del historial de ventas.
- Reporte de ingresos y facturas realizadas.
- Comunicación Cliente-Servidor mediante Sockets.
- Manejo de múltiples conexiones mediante hilos.
- Persistencia mediante Apache Derby.
- Manejo de transacciones mediante commit y rollback.

## Tecnologías utilizadas

- Java
- Java Swing
- Java Sockets
- JDBC
- Apache Derby
- NetBeans IDE
- Git / GitHub

## Requisitos

Para ejecutar el proyecto se recomienda:

- JDK 21
- Apache NetBeans
- Apache Derby
- Java DB / Derby JDBC Driver

## Base de datos

La base de datos utilizada por el proyecto se llama:

FideCompro

Durante el desarrollo del proyecto, la base de datos fue almacenada localmente en:

C:\Apache\DerbyDatabases\FideCompro

Esta ubicación corresponde al entorno utilizado durante el desarrollo y puede ser diferente en otro equipo.

La conexión utilizada desde NetBeans es:

jdbc:derby://localhost:1527/FideCompro

En el entorno de desarrollo original, NetBeans muestra la conexión como:

jdbc:derby://localhost:1527/FideCompro [Diego on DIEGO]

La parte `[Diego on DIEGO]` corresponde al usuario/equipo utilizado durante el desarrollo y no forma parte de la URL JDBC que debe utilizarse en otro equipo.

## Creación de las tablas

En la raíz del proyecto se incluye el archivo:

database.sql

Este archivo contiene la estructura necesaria para crear las siguientes tablas:

- CLIENTES
- PRODUCTOS
- USUARIOS
- FACTURAS
- DETALLEFACTURA

También crea el usuario Administrador inicial necesario para ingresar al sistema.

## Configuración inicial

1. Iniciar Apache Derby.

2. Crear una base de datos llamada:

   FideCompro

3. Conectarse a la base de datos desde NetBeans utilizando:

   jdbc:derby://localhost:1527/FideCompro

4. Ejecutar el archivo `database.sql`.

5. Verificar que se hayan creado las cinco tablas.

6. Verificar que exista el usuario Administrador inicial.

## Usuario inicial

Para ingresar por primera vez:

Usuario: admin

Contraseña: admin123

Rol: Administrador

Una vez dentro del sistema pueden crearse usuarios adicionales desde el módulo Usuarios.

## Ejecución del sistema

El sistema utiliza una arquitectura Cliente-Servidor, por lo que primero debe iniciarse el servidor.

### Paso 1 - Iniciar el servidor

Ejecutar:

src/servidor/VentanaServidor.java

Presionar:

Iniciar Servidor

La aplicación mostrará:

Servidor iniciado

El servidor utiliza el puerto:

5000

### Paso 2 - Ejecutar la aplicación

Ejecutar el proyecto normalmente desde NetBeans.

La clase principal configurada es:

vista.Login

Se mostrará la ventana de inicio de sesión.

### Paso 3 - Iniciar sesión

Utilizar inicialmente:

Usuario: admin

Contraseña: admin123

Después del inicio de sesión se mostrará el Menú Principal.

## Estructura principal

El código fuente está organizado en los siguientes paquetes:

### conexion

Contiene la conexión JDBC con Apache Derby.

### interfaces

Contiene las interfaces utilizadas por las clases del sistema.

### modelo

Contiene las clases que representan las entidades y lógica principal:

- Persona
- Cliente
- Producto
- Usuario
- Factura
- DetalleFactura

### servidor

Contiene el servidor y el manejo de conexiones mediante hilos.

### util

Contiene clases auxiliares y excepciones personalizadas.

### vista

Contiene las interfaces gráficas:

- Login
- MenuPrincipal
- Clientes
- Productos
- Inventario
- Facturacion
- Reportes
- Usuarios

## Arquitectura general

El funcionamiento general del sistema es:

Interfaz gráfica
→ Socket
→ Servidor
→ JDBC
→ Apache Derby

El servidor procesa las solicitudes enviadas por las interfaces gráficas y realiza las operaciones correspondientes sobre la base de datos.

## Facturación

Al generar una factura, el sistema:

1. Selecciona un cliente registrado.
2. Selecciona uno o varios productos.
3. Valida la cantidad disponible.
4. Calcula el subtotal.
5. Calcula el impuesto.
6. Calcula el total.
7. Envía la factura al servidor.
8. Registra la factura en FACTURAS.
9. Registra los productos vendidos en DETALLEFACTURA.
10. Descuenta automáticamente las cantidades de PRODUCTOS.
11. Genera un archivo físico de la factura.

Los números de factura se presentan visualmente con el formato:

FAC-1
FAC-2
FAC-3

## Repositorio

Código fuente disponible en:

https://github.com/D-Lanu/FacturacionFidecompro
