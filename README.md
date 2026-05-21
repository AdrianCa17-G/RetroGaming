# Inventario de Videojuegos Retro

## Descripción

Este proyecto consiste en una aplicación de consola desarrollada en Java para administrar un inventario de videojuegos clásicos. El sistema permite registrar videojuegos, listar el inventario, buscar juegos por plataforma y guardar la información en archivos mediante serialización.

El objetivo principal es evitar la pérdida de datos cuando el programa se cierra o la computadora se apaga.s

---

## Clases del Proyecto

<img src="https://github.com/AdrianCa17-G/RetroGaming/blob/main/Imagenes/Clases.png" alt="Texto alternativo" width="300"/>

### Videojuego

Esta clase representa un videojuego.

<img src="https://github.com/AdrianCa17-G/RetroGaming/blob/main/Imagenes/clase_videojuego_1.png" alt="Texto alternativo"  width="750" height="700"/>
<img src="https://github.com/AdrianCa17-G/RetroGaming/blob/main/Imagenes/clase_videojuego_2.png" alt="Texto alternativo"  width="550" height="400"/>

#### Atributos

- Título
- Plataforma
- Año de lanzamiento
- Precio

#### Métodos

- Constructor
- Getters y Setters
- Mostrar información

---

### Inventario

Esta clase administra la lista de videojuegos.

<img src="https://github.com/AdrianCa17-G/RetroGaming/blob/main/Imagenes/clase_inventario_1.png" alt="Texto alternativo"  width="750" height="700"/>
<img src="https://github.com/AdrianCa17-G/RetroGaming/blob/main/Imagenes/clase_inventario_2.png" alt="Texto alternativo"  width="750" height="600"/>

#### Funciones

- Agregar videojuegos
- Listar inventario
- Buscar por plataforma
- Guardar datos
- Cargar datos

---

### Principal

Contiene el método `main` donde se prueba todo el programa.

<img src="https://github.com/AdrianCa17-G/RetroGaming/blob/main/Imagenes/clase_principal_1.png" alt="Texto alternativo"  width="500" height="500"/>
<img src="https://github.com/AdrianCa17-G/RetroGaming/blob/main/Imagenes/clase_principal_2.png" alt="Texto alternativo"  width="600" height="700"/>
<img src="https://github.com/AdrianCa17-G/RetroGaming/blob/main/Imagenes/clase_principal_3.png" alt="Texto alternativo"  width="600" height="700"/>
<img src="https://github.com/AdrianCa17-G/RetroGaming/blob/main/Imagenes/clase_principal_4.png" alt="Texto alternativo"  width="600" height="700"/>

El programa, permite al usuario mediante un menu interactivo, realizar las siguientes funciones:

1. Agregar videojuegos
2. Muestra el inventario
3. Buscar el videojuego por plataforma
4. Guardar los datos del registro de los videojuegos ingresados
5. Carga los datos nuevamente
6. Salir y terminar el menu

---

# Demostración del Programa

## 1. Creación del menu de inventario

Al iniciar el programa se crea un objeto de tipo `Inventario`, el cual almacenará todos los videojuegos ingresados por el usuario.

<img src="https://github.com/AdrianCa17-G/RetroGaming/blob/main/Testeo_Programa/Menu.png" alt="Texto alternativo"  width="300"/>

---

## 2. Ingreso de videojuegos

El usuario selecciona la opción **Agregar videojuego** e ingresa:

- Título
- Plataforma
- Año de lanzamiento
- Precio

Cada videojuego es agregado correctamente al inventario.

<img src="https://github.com/AdrianCa17-G/RetroGaming/blob/main/Testeo_Programa/Agregar_Videojuego.png" alt="Texto alternativo" width="300"/>

---

## 3. Mostrar inventario

La opción **Mostrar inventario** permite visualizar todos los videojuegos almacenados en el sistema.

<img src="https://github.com/AdrianCa17-G/RetroGaming/blob/main/Testeo_Programa/Mostrar_Inventario.png" alt="Texto alternativo"  width="300"/>

---

## 4. Buscar videojuegos por plataforma

El usuario puede buscar videojuegos escribiendo una plataforma específica, por ejemplo:

- NES
- PlayStation
- SEGA

El sistema muestra únicamente los juegos que pertenecen a esa plataforma.

<img src="https://github.com/AdrianCa17-G/RetroGaming/blob/main/Testeo_Programa/Buscar_Plataforma.png" alt="Texto alternativo"  width="300"/>

---

## 5. Guardar datos

La opción **Guardar datos** serializa el inventario y crea el archivo `inventario.dat`.

Esto permite conservar la información incluso después de cerrar el programa.

<img src="https://github.com/AdrianCa17-G/RetroGaming/blob/main/Testeo_Programa/Guardar_Datos.png" alt="Texto alternativo"  width="300"/>

---

## 6. Cargar datos

La opción **Cargar datos** recupera la información almacenada en el archivo `inventario.dat`.

Los videojuegos vuelven a cargarse correctamente en el inventario.

<img src="https://github.com/AdrianCa17-G/RetroGaming/blob/main/Testeo_Programa/Cargar_Datos.png" alt="Texto alternativo"  width="300"/>

---

## 7. Salida del programa

Finalmente, el usuario puede cerrar el sistema utilizando la opción **Salir**.

<img src="https://github.com/AdrianCa17-G/RetroGaming/blob/main/Testeo_Programa/Salir.png" alt="Texto alternativo"  width="300"/>

## Autor

Proyecto realizado para práctica de clases, objetos y serialización en Java.
