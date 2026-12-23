# 🐾 Tamagotchi en Java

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
| 💰 Dinero | Empiezas con 50. Sirve para comprar comida en la tienda |

### Menú principal

| Opción | Qué hace |
|---|---|
| 1. Dar de comer | Eliges qué darle de entre la comida que tengas. Si no tienes, te avisa de que compres en la tienda |
| 2. Jugar | Dados 🎲, Piedra ✊, papel ✋ o tijera ✌️, o Slots 🎰. En dados y piedra-papel-tijera, si ganas: +2 felicidad, +20 monedas, −2 energía; si pierdes: −1 felicidad. Los slots se explican más abajo |
| 3. Dormir | +4 energía, −1 felicidad |
| 4. Acariciar | Pasa algo aleatorio (3 situaciones distintas) y sube la felicidad |
| 5. Duchar | Al azar: o la atrapas (queda limpia pero menos feliz) o se escapa (se ensucia más) |
| 6. Tienda | Muestra tu dinero y los productos con su precio. Puedes comprar varias cosas antes de salir |
| 7. Ver estado | Muestra las stats y un mensaje según cómo esté la mascota |
| 8. Salir | Termina el programa |

### Comida y precios

| Producto | Precio |
|---|---|
| 🌯 Durum con EXTRA de carne y salsa blanca | 15 💰 |
| 🎂 Pastel de boda gigante | 20 💰 |
| 💪 Batido de proteínas | 10 💰 |
| 🥔 Bravas con salsa rosa | 8 💰 |
| 🍓 Petitsuis | 5 💰 |
| ⚡ Monster | 12 💰 |

Cada comida afecta de forma distinta a las stats.

### Slots 🎰
- Cada tirada cuesta **10 💰**. Si tienes menos de 10, no puedes jugar.
- Pulsa **Enter** (o escribe `si`) para tirar, o escribe cualquier otra cosa para salir.
- **Doble** (2 frutas iguales): +15 💰 y puntos según la fruta.
- **Triple** (3 frutas iguales): +50 💰, más puntos y +2 felicidad.
- Las frutas normales salen más y el 💎 muy poco, por eso es la que da más puntos.
- Al salir, los puntos se cambian por dinero (1 💰 por cada 2 puntos) y la mascota pierde 1 de energía.

### Muerte y reinicio 💀
Si la **energía**, el **hambre** o la **felicidad** llegan a 0, la mascota muere. El programa pregunta si quieres una nueva mascota: si respondes `Si`, empieza una partida nueva desde el principio (nuevo nombre, aspecto y todas las stats a 5).

---
