# TechStoreSystem

Aplicación de escritorio desarrollada en **Java** con interfaz gráfica (**Java Swing**) en **Apache NetBeans IDE 25** para la gestión integral de una tienda de tecnología: autenticación, inventario de productos, punto de venta y centro de reportes[cite: 24, 25, 27].

## Funcionalidades

El sistema está dividido en los siguientes módulos principales:

1. **Inicio de Sesión (`Login`)**
   * Pantalla de autenticación con campos para **Ingresar Usuario** e **Ingresar Contraseña**, junto con los botones **Entrar** y **Salir**[cite: 24].

2. **Gestión de Inventario (`Inventario`)**
   * Tabla principal que muestra los productos registrados con las columnas: `ID`, `Nombre`, `Tipo`, `Precio Base` y `Precio Final` (con cálculo automático de IVA, ej. de `$3000000.0` a `$3570000.0`).
   * Accesos directos a: **Nuevo Producto**, **Ver Reportes**, **Ir a Caja** y **Salir**[cite: 25].

3. **Registro de Productos (`Datos`)**
   * Formulario para añadir nuevos artículos indicando **Nombre**, **ID**, **Precio**, **Tipo** (menú desplegable: **Hardware** o **Software**), **Garantía (Meses)** y **Cantidad Inicial**.
   * Botones para **GUARDAR** o **CANCELAR** el registro[cite: 26].

4. **Punto de Venta (`Venta`)**
   * Búsqueda de productos por **ID del producto** (**BUSCAR**).
   * Área de visualización **Datos del producto** para confirmar la información antes de vender.
   * Campo de **Cantidad a vender**, botón **VENDER** y botón **VOLVER** para regresar al inventario[cite: 30].

5. **Centro de Reportes TechStore**
   * Ventana organizada en **3 pestañas** con botón **Regresar al Inventario**:
     * **1. Historial de Ventas:** Tabla detallada con `Fecha y Hora Exacta`, `Producto`, `Cant` y `Total ($)`[cite: 27].
     * **2. Stock Actual:** Control de existencias con `ID`, `Producto`, `Stock` y `Tipo`[cite: 28].
     * **3. Matriz Anual (Dinero):** Resumen mensual de ingresos por `Categoría` (**Hardware** y **Software**) de **Ene** a **Dic**[cite: 29].

## Tecnologías utilizadas

* **Java** (Programación Orientada a Objetos, herencia, polimorfismo y arreglos bidimensionales/matrices)
* **Java Swing** (Interfaz gráfica de usuario con `JFrame`, `JTabbedPane`, tablas y formularios)
* **Apache NetBeans IDE 25**[cite: 24]

## Requisitos previos

* Tener instalado el **JDK** (Java Development Kit).
* Tener instalado **Apache NetBeans IDE** (o cualquier IDE compatible con Java).


