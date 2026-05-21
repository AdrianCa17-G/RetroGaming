# Inventario de Videojuegos Retro

## Descripción

Este proyecto consiste en una aplicación de consola desarrollada en Java para administrar un inventario de videojuegos clásicos. El sistema permite registrar videojuegos, listar el inventario, buscar juegos por plataforma y guardar la información en archivos mediante serialización.

El objetivo principal es evitar la pérdida de datos cuando el programa se cierra o la computadora se apaga.s

---

## Clases del Proyecto

### Videojuego

Esta clase representa un videojuego.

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

#### Funciones

- Agregar videojuegos
- Listar inventario
- Buscar por plataforma
- Guardar datos
- Cargar datos

---

### Principal

Contiene el método `main` donde se prueba todo el programa.

El programa:

1. Crea videojuegos
2. Los agrega al inventario
3. Muestra el inventario
4. Guarda los datos
5. Carga los datos nuevamente

---

## Tecnologías usadas

- Java
- Programación Orientada a Objetos
- ArrayList
- Serialización

---

## Autor

Proyecto realizado para práctica de clases, objetos y serialización en Java.
