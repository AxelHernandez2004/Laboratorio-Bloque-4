# Proyecto: Simulador de Parque de Dinosaurios 

Este proyecto es una tarea de simulación por turnos hecha en **Java 17** usando **Maven** para jalar las librerías. Lo que hace el programa es simular cómo funciona un parque temático, controla el movimiento de los turistas por diferentes zonas, checa que las áreas no se saturen y maneja eventos sorpresa como fallas de luz o escapes de dinosaurios

## 🛠️ Herramientas que usé


* **Java 17** (Lenguaje principal)
* **Maven** (Para administrar el proyecto y las dependencias)
* **H2 Database** (Base de datos en memoria para guardar rápido los datos)
* **Liquibase** (Para crear las tablas de la base de datos automáticamente con scripts)
* **JUnit 5** (Para las pruebas unitarias)

## 📐 Patrones de Diseño aplicados
1. **Singleton (en ConfigService):** Lo usé para tener una sola instancia que lea el archivo `config.properties` y comparta esa configuración con todo el programa sin repetir código.
2. **Polimorfismo (en Dinosaurio):** La clase `Dinosaurio` es una clase abstracta y sus hijos (`Carnivoro` y `Herbivoro`) cambian su comportamiento al momento de comer (sobreescritura de métodos).

## Cómo compilar y correr el proyecto

### Requisitos
Tener instalado Java 17 y Maven configurado en la compu.

### Para correr la simulación
Abre la terminal en la carpeta del proyecto y pon este comando para limpiar, compilar y arrancar todo:
```bash
mvn clean package exec:java "-Dexec.mainClass=com.parque.dinos.Main"