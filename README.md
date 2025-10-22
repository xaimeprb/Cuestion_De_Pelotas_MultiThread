# Cuestion_De_Pelotas_MultiThread
Juego de pelotas en Java (Swing + hilos/MVC)

# 🟣 Pelotillas

**Pelotillas** es un pequeño juego desarrollado en **Java 20** con **Swing**, **Maven** y el patrón **MVC**, como práctica para 2º de DAM.  
En él, varias pelotas se mueven por una arena, rebotan en los bordes, colisionan entre sí y algunas pueden ser “depredadoras” que se comen a las más pequeñas.  
Además, el usuario puede controlar una pelota jugadora y pausar o reanudar la simulación.

---

## 🚀 Características principales

- 🧩 Arquitectura **Modelo–Vista–Controlador (MVC)**.
- ⚙️ **Multihilo**: cada pelota corre en su propio hilo.
- 🎮 **Control por teclado** para mover una pelota.
- ⏸️ **Pausa global** (todas las pelotas se detienen y reanudan).
- 🖼️ **Cargar imagen personalizada** para una pelota desde el explorador de archivos.
- 🧠 **Colisiones inteligentes**:
  - Rebotes entre pelotas.
  - Pelotas “depredadoras” que absorben a las pequeñas.
- 🌈 **Colores aleatorios** para pelotas normales.
- 💻 Interfaz con **Swing** (sin librerías externas).
