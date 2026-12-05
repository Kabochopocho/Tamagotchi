# 🐾 Tamagotchi en Java

**Autor/a:** [Tu nombre y apellidos]
**Módulo:** MP03 Programación — Actividad 1

Mascota virtual por consola hecha en Java. Hay que alimentarla, jugar con ella, dejarla dormir y cuidarla para que no se muera. Todo funciona con texto y emojis.

---

## ▶️ Cómo ejecutarlo

1. Necesitas tener instalado Java (JDK).
2. Abre el archivo `tamagotchi.java` en tu IDE (IntelliJ, VS Code...) y dale a **Run**.
   O desde la terminal:
   ```bash
   javac tamagotchi.java
   java tamagotchi
   ```
3. Escribe el número de la opción que quieras y pulsa **Enter**.

> ⚠️ **Si los emojis o los acentos se ven raros** (`?`, cuadraditos o símbolos tipo `ƒÉ¥`), no es un error del programa: es que la terminal de Windows no está en UTF-8. Mira el apartado [🛠️ Cómo ver bien los emojis](#️-cómo-ver-bien-los-emojis).

---

## 🛠️ Cómo ver bien los emojis

Para que se vean bien hacen falta **dos cosas**: que Java envíe el texto en UTF-8 y que la terminal lo lea en UTF-8. Si solo se hace una de las dos, siguen saliendo mal.

### En IntelliJ
1. Ve a *Run → Edit Configurations...*
2. Haz clic en *Modify options → Add VM options* y escribe:
   ```
   -Dstdout.encoding=UTF-8
   ```
3. Dale a **OK** y vuelve a ejecutar.
4. Si los acentos se ven mal dentro del código, ve a *File → Settings → Editor → File Encodings* y ponlo todo en **UTF-8**.

### En VS Code (Windows)

**Opción rápida (cada vez que abras una terminal):**
Con el programa **parado** (que la última línea de la terminal sea la ruta de la carpeta, por ejemplo `C:\...\Tamagotchi>`), escribe:
```
chcp 65001
```
y después dale a **Run**.

> ❗ No lo escribas mientras el programa está esperando una respuesta: lo leería como si fuera tu elección en el menú y daría error (`InputMismatchException`).

**Opción permanente (solo una vez por ordenador):**

1. Pulsa **Ctrl + Shift + P** → *Preferences: Open User Settings (JSON)* y añade dentro de las llaves `{ }` (con una coma al final de la línea anterior si hay más):
   ```json
   "java.debug.settings.vmArgs": "-Dfile.encoding=UTF-8 -Dstdout.encoding=UTF-8 -Dstdin.encoding=UTF-8",
   "terminal.integrated.defaultProfile.windows": "Command Prompt"
   ```
   Guarda con **Ctrl + S**.
2. Abre una terminal nueva en VS Code (con el **+**) y pega este comando, que hace que `cmd` arranque siempre en UTF-8:
   ```
   reg add "HKCU\Software\Microsoft\Command Processor" /v AutoRun /t REG_SZ /d "@chcp 65001>nul" /f
   ```
   Debería decir *"La operación se completó correctamente"*.
3. Cierra **todas** las terminales con la papelera 🗑️ y vuelve a darle a **Run**.

Para deshacer el paso 2:
```
reg delete "HKCU\Software\Microsoft\Command Processor" /v AutoRun /f
```

---

## 🎮 Instrucciones de uso

### Al empezar
1. Eliges el aspecto de tu mascota (🐻 🐹 🐰 🐶 🐱 🐥).
2. Le pones un nombre.
3. Confirmas si está todo bien (`false`) o si quieres cambiar algo (`true`).

### Estadísticas
Todas empiezan en **5** y van de **0 a 10**:

| Stat | Qué significa |
|---|---|
| ⚡ Energía | Si llega a 0, la mascota muere |
| 🍔 Hambre | Cuanto más alta, más llena está. Si llega a 0, muere |
| 😊 Felicidad | Si llega a 0, muere |
| 🧼 Limpieza | Extra: baja al comer y se recupera duchándola |
| 🪙 Dinero | Empiezas con 50. Sirve para comprar comida en la tienda |

### Menú principal

| Opción | Qué hace |
|---|---|
| 1. Dar de comer | Eliges qué darle de entre la comida que tengas. Si no tienes, te avisa de que compres en la tienda |
| 2. Jugar | Dados 🎲 o Piedra ✊, papel ✋ o tijera ✌️. Si ganas: +2 felicidad, +20 monedas, −2 energía. Si pierdes: −1 felicidad |
| 3. Dormir | +4 energía, −1 felicidad |
| 4. Acariciar | Pasa algo aleatorio (3 situaciones distintas) y sube la felicidad |
| 5. Duchar | Al azar: o la atrapas (queda limpia pero menos feliz) o se escapa (se ensucia más) |
| 6. Tienda | Muestra tu dinero y los productos con su precio. Puedes comprar varias cosas antes de salir |
| 7. Ver estado | Muestra las stats y un mensaje según cómo esté la mascota |
| 8. Salir | Termina el programa |

### Comida y precios

| Producto | Precio |
|---|---|
| 🌯 Durum con EXTRA de carne y salsa blanca | 15 🪙 |
| 🎂 Pastel de boda gigante | 20 🪙 |
| 💪 Batido de proteínas | 10 🪙 |
| 🥔 Bravas con salsa rosa | 8 🪙 |
| 🍓 Petitsuis | 5 🪙 |
| ⚡ Monster | 12 🪙 |

Cada comida afecta de forma distinta a las stats.

### Muerte y reinicio 💀
Si la **energía**, el **hambre** o la **felicidad** llegan a 0, la mascota muere. El programa pregunta si quieres una nueva mascota: si respondes `Si`, empieza una partida nueva desde el principio (nuevo nombre, aspecto y todas las stats a 5).

---

## ✅ Criterios de evaluación

**RA3:** Escribe y depura código, analizando y utilizando las estructuras de control del lenguaje.

| Criterio | Dónde se aplica en el programa |
|---|---|
| **3.b** Se han utilizado estructuras de repetición | Bucles `do-while`: el bucle grande para reiniciar la partida, el de elegir mascota, el del menú principal (se repite hasta salir o morir) y el de la tienda |
| **3.c** Se han reconocido las posibilidades de las sentencias de salto | `break` en cada `case` de los `switch` para no pasar al siguiente caso, y el uso de condiciones en los bucles para salir de ellos |
| **3.e** Se han creado programas ejecutables utilizando diferentes estructuras de control | `switch` para los menús, `if / else if / else` para los juegos, la tienda, Ver estado y la muerte, operadores `&&` y `\|\|`, y `Random` para los dados, piedra-papel-tijera, la ducha y las caricias |

---

## ✨ Extras y decisiones propias

- **Limpieza:** estadística nueva que baja al comer y sube al duchar.
- **Duchar:** con resultado aleatorio (la atrapas o se escapa).
- **Acariciar:** 3 situaciones aleatorias distintas.
- **Tienda con 6 productos:** cada comida se compra y se guarda por separado, en vez de una "comida" genérica.
- **Opción de volver al menú** en comida y juegos, por si te arrepientes.
- **Dinero:** no tiene límite máximo (para poder ahorrar) y ganar un juego da +20 monedas en vez de +3, para que la tienda tenga sentido con estos precios.
- **Efecto máquina de escribir:** los textos de historia aparecen letra a letra gracias al método `escribir()`, que recorre el texto con un bucle `while` y hace una pausa con `Thread.sleep()` entre letra y letra. Los menús salen de golpe para que el juego no se haga lento.
- **Empate en los dados:** el señor te invita a un Cacaolat (+2 hambre, +1 felicidad).
