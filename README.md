# Actividad Sumativa 1: Consumo de Agua 💧

**Autor:** Fabrizio Fernandini  
**Ramo:** Fundamentos de Programación
**Sección:** 005A

**Descripción:** Programa en Java que calcula y simula el consumo diario recomendado de agua (en litros) basándose en la temperatura ambiental ingresada por el usuario.

---

## 🚀 Características
* **Estructuras de decisión (`if-else`):** Determina el tipo de clima y la cantidad de botellas de agua necesarias según los grados Celsius.
* **Estructuras de repetición (`while`):** Simula la entrega de botellas de 500 CC de forma secuencial y calcula el volumen acumulado.

## 📊 Reglas de Consumo

| Temperatura (°C)   | Tipo de Clima  | Botellas de 500CC Requeridas |
|--------------------|----------------|------------------------------|
| Menor o igual a 10 | Hace frío      | 2                            |
| Entre 11 y 25      | Clima templado | 4                            |
| Entre 26 y 40      | Hace calor     | 6                            |
| Mayor a 40         | Calor extremo  | 8                            |

---

## 🛠️ Requisitos e Instalación

1. Tener instalado el **Java Development Kit (JDK)** versión 8 o superior.
2. Un IDE compatible (como **IntelliJ IDEA** o **NetBeans**).

### Ejecución rápida
Puedes compilar y ejecutar el programa desde la terminal con los siguientes comandos dentro de la carpeta del archivo:

```bash
javac ConsumoAgua.java
java consumoagua.ConsumoAgua
```

---

## 📝 Ejemplo de Uso

**Entrada por consola:**
```text
Ingresa la temperatura (grados C): 
28
```

**Salida esperada:**
```text
Toma tu botella N. 1 de agua de 500CC para no deshidratarte, el acumulado es 0.5.
Toma tu botella N. 2 de agua de 500CC para no deshidratarte, el acumulado es 1.0.
Toma tu botella N. 3 de agua de 500CC para no deshidratarte, el acumulado es 1.5.
Toma tu botella N. 4 de agua de 500CC para no deshidratarte, el acumulado es 2.0.
Toma tu botella N. 5 de agua de 500CC para no deshidratarte, el acumulado es 2.5.
Toma tu botella N. 6 de agua de 500CC para no deshidratarte, el acumulado es 3.0.
Consumo total de agua al final del dia: 3.0 litros.
```