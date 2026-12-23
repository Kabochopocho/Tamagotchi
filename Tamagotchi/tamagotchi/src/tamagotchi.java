import java.util.*;

public class tamagotchi {

    public static void main(String[] args) throws InterruptedException { // "throws InterruptedException" esto lo tengo que poner para poder usar "Thread.sleep" si no lo pones da error y no arranca, esto es para el juego de la máquina de slots, porque quise poner que girase
        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int energia, hambre, felicidad, dinero, limpieza;
        int durum, pastel, batido, bravas, petitsuis, monster;

        int op_comida;
        int op_jugar;
        int actividad;
        int mascota_tipo;
        boolean cambiar;
        boolean viva;
        boolean otraPartida;

        String emoji;
        String nombre;

        do { // BUCLE GRANDE (PARTIDA NUEVA SI AMOCHA)

            // VALORES INICIALES
            energia = 5;
            hambre = 5;
            felicidad = 5;
            dinero = 50;
            limpieza = 5;
            durum = 0;
            pastel = 0;
            batido = 0;
            bravas = 0;
            petitsuis = 0;
            monster = 0;
            viva = true;

            // SELECCIÓN MASCOTA
            do {
                System.out.println("\n");
                System.out.println("\n");
                escribir("Bienvenido a TAMAGOTCHI MOCHI!!");
                System.out.println("\n");

                do {
                    System.out.println("🐾 Elige a tu nueva mascota! 🐾");
                    System.out.println("[1] \uD83D\uDC3B");
                    System.out.println("[2] \uD83D\uDC39");
                    System.out.println("[3] \uD83D\uDC30");
                    System.out.println("[4] \uD83D\uDC36");
                    System.out.println("[5] \uD83D\uDC31");
                    System.out.println("[6] \uD83D\uDC25");
                    System.out.println("\n");

                    mascota_tipo = sc.nextInt();
                    sc.nextLine();

                    emoji = ""; // para que me salga emoji en vez de números

                    switch (mascota_tipo) {
                        case 1:
                            emoji = ("\uD83D\uDC3B");
                            break;
                        case 2:
                            emoji = ("\uD83D\uDC39");
                            break;
                        case 3:
                            emoji = ("\uD83D\uDC30");
                            break;
                        case 4:
                            emoji = ("\uD83D\uDC36");
                            break;
                        case 5:
                            emoji = ("\uD83D\uDC31");
                            break;
                        case 6:
                            emoji = ("\uD83D\uDC25");
                            break;
                        default:
                            escribir("Esa mascota no está disponible ahora mismo... Elige otra!");
                    }
                    System.out.println("\n");
                } while (mascota_tipo < 1 || mascota_tipo > 6);

                // ELIGES EL NOMBRE

                escribir("Buena elección!");
                escribir("Cómo quieres que se llame?");
                nombre = sc.nextLine();
                System.out.println("\n");
                escribir("Tu mascota es " + emoji + " y se llama " + nombre);

                // ALGO QUE CAMBIAR ANTES DE EMPEZAR?

                System.out.println("Es correcto o quieres cambiar algo? (false:correcto/ true:cambiar algo)");
                System.out.println("\n");
                cambiar = sc.nextBoolean();
                sc.nextLine();

                if (!cambiar) { // si cambiar es true vuelve a cambiarlo to
                    System.out.println("\n");
                    escribir("Muy bien!");
                    escribir("Dale la bienvenida a " + nombre + " !!!");
                    System.out.println("\n");
                }
            } while (cambiar); // si cambiar es false cierra bucle y sigue con el resto del programa
            do {
                System.out.println(emoji + " " + nombre);
                System.out.println("✨  | ⚡ Energía: " + energia + " | 🍔 Hambre: " + hambre + " | 😊 Felicidad: " + felicidad + " | 💰 Dinero: " + dinero + " | 🧼 Limpieza: " + limpieza + "  | ✨");
                System.out.println("=======================================================================================");
                System.out.println("\n");

                System.out.println("Qué quieres hacer?");
                System.out.println("==================");
                System.out.println("1. Dar de comer");
                System.out.println("2. Jugar");
                System.out.println("3. Dormir");
                System.out.println("4. Acariciar");
                System.out.println("5. Duchar");
                System.out.println("6. Tienda");
                System.out.println("7. Ver estado");
                System.out.println("8. Salir 💀❌");
                System.out.println("\n");
                actividad = sc.nextInt();
                switch (actividad) {
                    // -------------------------------------------------------------------
                    case 1: // DAR DE COMER
                        System.out.println("Has elegido: --- Dar de comer ---");
                        System.out.println("\n");

                        System.out.println("Qué quieres darle de comer?");
                        System.out.println("===========================");
                        System.out.println("1. Durum con EXTRA de carne y salsa blanca 🌯 (x" + durum + ")");
                        System.out.println("2. Pastel de boda gigante 🎂 (x" + pastel + ")");
                        System.out.println("3. Batido de proteínas 💪 (x" + batido + ")");
                        System.out.println("4. Bravas con salsa rosa 🥔 (x" + bravas + ")");
                        System.out.println("5. Un Petitsuis 🍓 (x" + petitsuis + ")");
                        System.out.println("6. Una Monster ⚡ (x" + monster + ")");
                        System.out.println("\n");
                        System.out.println("7. Volver al menú 🔙");
                        System.out.println("\n");

                        op_comida = sc.nextInt();

                        switch (op_comida) {
                            case 1:
                                if (durum > 0) {
                                    System.out.println("Has elegido darle: --- Durum con EXTRA de carne y salsa blanca 🌯 ---");
                                    System.out.println("\n");
                                    escribir("Está claro que luego cagará potente...");
                                    energia++;
                                    hambre += 5;
                                    felicidad += 3;
                                    limpieza -= 4;
                                    durum--;
                                } else {
                                    System.out.println("No te queda ningún Durum. Compra en la tienda.");
                                }
                                break;

                            case 2:
                                if (pastel > 0) {
                                    System.out.println("Has elegido darle: --- Pastel de boda gigante 🎂 ---");
                                    System.out.println("\n");
                                    escribir("Parece que la mitad del Pastel se le cayó encima... pero estaba muy rico bofff");
                                    energia++;
                                    hambre += 4;
                                    felicidad += 2;
                                    limpieza -= 5;
                                    pastel--;
                                } else {
                                    System.out.println("No te queda ningún Pastel. Compra en la tienda.");
                                }
                                break;
                            case 3:
                                if (batido > 0) {
                                    System.out.println("Has elegido darle: --- Batido de proteínas 💪 ---");
                                    System.out.println("\n");
                                    escribir("Gracias al batido se ha puesto como un culturista, mejor que le des lo que quiere antes de que salgas mal parado...");
                                    energia += 2;
                                    hambre += 4;
                                    felicidad += 3;
                                    batido--;
                                } else {
                                    System.out.println("No te queda ningún Batido. Compra en la tienda.");
                                }
                                break;
                            case 4:
                                if (bravas > 0) {
                                    System.out.println("Has elegido darle: --- Bravas con salsa rosa 🥔 ---");
                                    System.out.println("\n");
                                    escribir("Le encantan, cómo no jiji");
                                    energia++;
                                    hambre += 3;
                                    felicidad += 3;
                                    limpieza -= 1;
                                    bravas--;
                                } else {
                                    System.out.println("No te quedan ningunas Bravas. Compra en la tienda.");
                                }
                                break;
                            case 5:
                                if (petitsuis > 0) {
                                    System.out.println("Has elegido darle: --- Un Petitsuis 🍓 ---");
                                    System.out.println("\n");
                                    escribir("Ahora tiene todo el morro rosa jhsjhs");
                                    energia++;
                                    hambre += 2;
                                    felicidad += 2;
                                    limpieza -= 2;
                                    petitsuis--;
                                } else {
                                    System.out.println("No te queda ningún Petitsuis. Compra en la tienda.");
                                }
                                break;
                            case 6:
                                if (monster > 0) {
                                    System.out.println("Has elegido darle: --- Una Monster ⚡ ---");
                                    System.out.println("\n");
                                    escribir("En serio le das una monster??? Ahora está que se sube por las paredes de cafeína!!!");
                                    energia += 7;
                                    felicidad += 2;
                                    limpieza -= 1;
                                    monster--;
                                } else {
                                    System.out.println("No te queda ninguna Monster. Compra en la tienda.");
                                }
                                break;
                            case 7:
                                System.out.println("Has elegido: --- Volver al menú 🔙 ---");
                                escribir("Nada, " + nombre + " no tiene hambre");
                                break;
                            default:
                                System.out.println("Opción no válida");
                                break;
                        }

                        break;
                    // -------------------------------------------------------------------
                    case 2: // JUGAR
                        System.out.println("Has elegido: --- Jugar ---");
                        System.out.println("\n");
                        System.out.println("A qué quieres jugar?");
                        System.out.println("===========================");
                        System.out.println("1. Dados 🎲");
                        System.out.println("2. Piedra ✊, Papel ✋ o Tijera ✌️");
                        System.out.println("3. Slots 🎰");
                        System.out.println("\n");
                        System.out.println("4. Volver al menú 🔙");
                        System.out.println("\n");

                        op_jugar = sc.nextInt();
                        switch (op_jugar) {
                            case 1:
                                System.out.println("Has elegido jugar a: --- Dados 🎲---");
                                System.out.println("\n");
                                escribir("..........");
                                System.out.println("\n");
                                escribir("Te has llevado a " + nombre + " a un casino para que te dé suerte");
                                escribir("...");
                                escribir("..");
                                escribir(".");
                                escribir("Un señor con pintas un poco extrañas os reta a los Dados");
                                System.out.println("\n");
                                escribir("Si sacas un número más alto que él ganas, va, tú puedes!!");
                                escribir(".");
                                escribir("..");
                                escribir("...");
                                escribir(nombre + " te mira con cara de preocupación...");
                                System.out.println("\n");

                                int dadoJugador = random.nextInt(6) + 1;
                                int dadoDesconocido = random.nextInt(6) + 1;

                                escribir("Has sacado un: " + dadoJugador + " 🎲");
                                escribir("El señor chungo ha sacado un: " + dadoDesconocido + " 🎲");

                                if (dadoJugador > dadoDesconocido) { // GANAS TÚ
                                    escribir("FELICIDADES HAS GANADO!!! 🎉");
                                    System.out.println("\n");
                                    escribir(nombre + " está feliz de que hayas ganado, que bonic jiji");
                                    escribir("El señor se ríe y te da el premio, en realidad daba miedo pero es to majo");
                                    felicidad += 2;
                                    dinero += 20;
                                    energia -= 2;
                                } else if (dadoJugador == dadoDesconocido) { // EMPATE
                                    escribir("UY EMPATE!!");
                                    System.out.println("\n");
                                    escribir("El señor decide invitarte a un Cacaolat por jugar con él, también le da chuches a " + nombre);
                                    escribir("Qué majo este señor!");
                                    hambre += 2;
                                    felicidad++;

                                } else { // GANA SEÑOR
                                    escribir("OH NO, HAS PERDIDO!!");
                                    System.out.println("\n");
                                    escribir("Al señor le sabe mal y no quiere que le pagues, él solo quería jugar con alguien");
                                    escribir("Que como da miedo nadie se le suele acercar para jugar pobrecito, qué triste..");
                                    felicidad--;
                                }

                                break;
                            case 2:
                                System.out.println("Has elegido jugar a: --- Piedra ✊, Papel ✋ o Tijera ✌️ ---");
                                System.out.println("\n");
                                System.out.println("Elige tu jugada:");
                                System.out.println("1. Piedra ✊");
                                System.out.println("2. Papel ✋");
                                System.out.println("3. Tijera ✌️");
                                System.out.println("\n");

                                int opJugador = sc.nextInt();
                                int opMascota = random.nextInt(3) + 1;

                                if (opJugador < 1 || opJugador > 3) {
                                    escribir("Esa jugada no existe... " + nombre + " se ha aburrido de esperar");
                                } else {

                                    String jugadaJugador;
                                    if (opJugador == 1) {
                                        jugadaJugador = "Piedra ✊";
                                    } else if (opJugador == 2) {
                                        jugadaJugador = "Papel ✋";
                                    } else {
                                        jugadaJugador = "Tijera ✌️";
                                    }

                                    String jugadaMascota;
                                    if (opMascota == 1) {
                                        jugadaMascota = "Piedra ✊";
                                    } else if (opMascota == 2) {
                                        jugadaMascota = "Papel ✋";
                                    } else {
                                        jugadaMascota = "Tijera ✌️";
                                    }

                                    System.out.println("\n");
                                    escribir("Has sacado: " + jugadaJugador);
                                    escribir(emoji + " " + nombre + " ha sacado: " + jugadaMascota);
                                    System.out.println("\n");

                                    // GANADOR
                                    if (opJugador == opMascota) {// EMPATE
                                        escribir("EMPATE!! Estáis igual de compenetrados, por eso dicen que las mascotas se parecen a los dueños?? jiji");

                                    } else if ((opJugador == 1 && opMascota == 3) ||
                                            (opJugador == 2 && opMascota == 1) ||
                                            (opJugador == 3 && opMascota == 2)) {
                                        escribir("HAS GANADO!!! 🎉");
                                        felicidad += 2;
                                        dinero += 20;
                                        energia -= 2;

                                    } else {// GANA MASCOTA
                                        escribir("HAS PERDIDO!! " + nombre + " se ríe de ti hsjshjs");
                                        felicidad--;
                                    }
                                }
                                break;
                            case 3:
                                System.out.println("Has elegido jugar a: --- Slots 🎰 ---");
                                System.out.println("\n");
                                sc.nextLine();

                                if (dinero < 10) {
                                    escribir("No te llega el dinero para jugar... 💸 Cada tirada cuesta 10 💰");
                                    break;
                                }

                                escribir("Mientras paseabas a " + nombre + " viste una máquina de Slots en tu bar de la esquina de confianza");
                                escribir("A lo mejor es tu día de suerte!!");
                                escribir (nombre + " te mira con cara de decepción...");
                                System.out.println("\n");

                                boolean tirarSlots = true;
                                int lineasSubir = 8; // cuántas líneas tiene que subir el cursor para volver arriba de la máquina
                                String respuestaSlots;
                                int puntos = 0;

                                String[] frutas = {"🍒", "🍒", "🍒", "🍒", "🍋", "🍋", "🍋", "🍋", "🍇", "🍇", "🍇", "🍇", "🍉", "🍉", "🍉", "🍉", "🔔", "🔔", "🔔", "⭐", "⭐", "💎"};
                                String[] tirada = new String[3];

                                System.out.println("╔══════════════════╗");
                                System.out.println("║   🎰 SLOTS 🎰    ║");
                                System.out.println("╠══════════════════╣");
                                System.out.print("║ ");
                                System.out.print(" |   |   |   |");
                                System.out.println("   ║");
                                System.out.println("╚══════════════════╝");
                                System.out.println("💰  " + dinero + " | ⭐ " + puntos + " puntos");
                                System.out.println("- Tirar?");

                                do {
                                    respuestaSlots = sc.nextLine();

                                    if (respuestaSlots.equalsIgnoreCase("si") || respuestaSlots.equals("")) {
                                        dinero -= 10;

                                        // DIBUJO MÁQUINA (aquí busqué varias cosas que no sabía hacer: cómo hacer el efecto de giro de los slots y también que no se moviera de sitio al hacer las tiradas (sin borrar la terminal) porque quedaba mejor)
                                        for (int vuelta = 0; vuelta < 15; vuelta++) {
                                            if (vuelta == 0) { // en la primera vuelta sube hasta la máquina anterior y borra todo lo de debajo, así no se repite la máquina
                                                System.out.print("\033[" + lineasSubir + "A\033[J"); // el "\033[J" borra todo lo que hay del cursor hacia abajo
                                            } else { // en las demás vueltas solo sube las 6 líneas de la máquina y la dibuja encima, así parece que gira
                                                System.out.print("\033[6A"); // el "\033[6A" sube el cursor 6 líneas
                                            }
                                            System.out.println("╔══════════════════╗");
                                            System.out.println("║   🎰 SLOTS 🎰    ║");
                                            System.out.println("╠══════════════════╣");
                                            System.out.print("║ ");
                                            for (int i = 0; i < 3; i++) {
                                                int posicion = random.nextInt(frutas.length);
                                                tirada[i] = frutas[posicion];
                                                System.out.print("| " + frutas[posicion] + " ");
                                            }
                                            System.out.print("|");
                                            System.out.println(" ║");
                                            System.out.println("╚══════════════════╝");
                                            System.out.println("💰  " + dinero + " | ⭐ " + puntos + " puntos");

                                            Thread.sleep(50 + vuelta * 15); // cada vez va más lento, espera un poco entre vuelta y vuelta (cada vez más) para que parezca que frena
                                        }

                                        //PREMIO (2 iguales)
                                        String frutaRepetida = "";
                                        String mensaje = ("\033[31m" + "Nada..." + "\033[0m");

                                        if (tirada[0].equals(tirada[1]) && !(tirada[0].equals(tirada[2]))) {
                                            frutaRepetida = tirada[0];
                                        } else if (tirada[0].equals(tirada[2]) && !(tirada[0].equals(tirada[1]))) {
                                            frutaRepetida = tirada[0];
                                        } else if (tirada[1].equals(tirada[2]) && !(tirada[1].equals(tirada[0]))) {
                                            frutaRepetida = tirada[1];
                                        }

                                        if (!frutaRepetida.equals("")) {
                                            mensaje = ("\033[36m" + "¡DOBLE!" + "\033[0m");
                                            if (frutaRepetida.equals("🍒")) {
                                                puntos += 5;
                                                dinero += 15;
                                            } else if (frutaRepetida.equals("🍋")) {
                                                puntos += 10;
                                                dinero += 15;
                                            } else if (frutaRepetida.equals("🍇")) {
                                                puntos += 15;
                                                dinero += 15;
                                            } else if (frutaRepetida.equals("🍉")) {
                                                puntos += 15;
                                                dinero += 15;
                                            } else if (frutaRepetida.equals("🔔")) {
                                                puntos += 20;
                                                dinero += 15;
                                            } else if (frutaRepetida.equals("⭐")) {
                                                puntos += 25;
                                                dinero += 15;
                                            } else if (frutaRepetida.equals("💎")) {
                                                puntos += 50;
                                                dinero += 15;
                                            }
                                        }

                                        //PREMIO (3 iguales)
                                        if (tirada[0].equals(tirada[1]) && tirada[0].equals(tirada[2])) {
                                            mensaje = ("\033[33m" + "¡PREMIO!" + "\033[0m");
                                            felicidad += 2;
                                            if (tirada[0].equals("🍒")) {
                                                puntos += 10;
                                                dinero += 50;
                                            } else if (tirada[0].equals("🍋")) {
                                                puntos += 20;
                                                dinero += 50;
                                            } else if (tirada[0].equals("🍇")) {
                                                puntos += 25;
                                                dinero += 50;
                                            } else if (tirada[0].equals("🍉")) {
                                                puntos += 25;
                                                dinero += 50;
                                            } else if (tirada[0].equals("🔔")) {
                                                puntos += 30;
                                                dinero += 50;
                                            } else if (tirada[0].equals("⭐")) {
                                                puntos += 50;
                                                dinero += 50;
                                            } else if (tirada[0].equals("💎")) {
                                                puntos += 100;
                                                dinero += 50;
                                            }
                                        }
                                        System.out.print("\033[1A\033[2K");
                                        System.out.println("💰  " + dinero + " | ⭐ " + puntos + " puntos");
                                        System.out.println(mensaje);
                                        lineasSubir = 9; // después de la primera tirada hay una línea más (la del mensaje), así que tiene que subir 9 

                                    } else {
                                        tirarSlots = false;
                                        System.out.println("\033[32m" + "Gracias por jugar :)" + "\033[0m");
                                    }

                                    if (dinero < 10) {
                                        tirarSlots = false;
                                        System.out.println("\033[31m" + "No te quedan tiradas lo siento :(" + "\033[0m");
                                    } else if (tirarSlots == true) {
                                        System.out.println("- Tirar?");
                                    }

                                } while (tirarSlots == true);

                                if (puntos > 0) {
                                    int premioPuntos = puntos / 2;
                                    dinero += premioPuntos;
                                    escribir("Has conseguido " + puntos + " puntos ⭐, que se cambian por " + premioPuntos + " 💰");
                                    escribir("Ahora tienes " + dinero + " 💰");
                                }

                                energia -= 1;
                                System.out.println("\n");
                                break;
                            
                            case 4:
                                System.out.println("Has elegido: --- Volver al menú 🔙 ---");
                                escribir(nombre + " se queda con las ganas de jugar...");
                                System.out.println("\n");
                                break;

                            default:
                                System.out.println("Opción no válida");
                                break;
                        }

                        break;
                    // -------------------------------------------------------------------
                    case 3: // DORMIR
                        System.out.println("Has elegido: --- Dormir ---");
                        System.out.println("\n");
                        escribir(nombre + " se ha ido a dormir 🛌💤");
                        System.out.println("\n");
                        System.out.println("zZzZz  " + emoji + "  zZzZz");
                        System.out.println("\n");
                        System.out.println(".Z..");
                        escribir("...z...");
                        System.out.println("......Z...");
                        escribir("Shhhhh no hagas ruido eh");
                        System.out.println("...z.....z.");
                        System.out.println("......");
                        escribir("...");
                        System.out.println("..Z.");
                        System.out.println("...ZZZ..z.");
                        escribir("Uy, parece que ronca un poco jiji");
                        System.out.println("..z...Z....");
                        System.out.println("...Z......");
                        escribir(".....z.");
                        System.out.println(".z..");
                        System.out.println(".Z..");
                        escribir("...z...");
                        System.out.println("......Z...");
                        escribir("...z.....z..z");
                        System.out.println("......zZz............");
                        System.out.println("\n");
                        energia += 4;
                        felicidad -= 1;
                        escribir("OH! Se despertó! Bon dia " + "☀️ " + emoji + " " + nombre + " ☀️" + " !!!");
                        break;
                    // -------------------------------------------------------------------
                    case 4: // ACARICIAR
                        System.out.println("Has elegido: --- Acariciar ---");
                        System.out.println("\n");

                        int caricias = random.nextInt(3);

                        if (caricias == 0) {
                            escribir(emoji + " " + nombre + " se acerca a ti con cara sabrosona");
                            System.out.println("\n");
                            escribir("Quiere que le acaricies");
                            System.out.println("\n");
                            escribir("Le haces PAT PAT hasta que se va feliz");
                            System.out.println("\n");
                            felicidad += 2;

                        } else if (caricias == 1) {
                            escribir("Te estiras en el sofá y " + emoji + " " + nombre + " se acurruca encima tuyo en bola");
                            System.out.println("\n");
                            escribir("Le acaricias hasta que os quedáis cao de sueño");
                            System.out.println("..z...Z....");
                            escribir("...Z......");
                            System.out.println(".....z.");
                            escribir(".z..");
                            System.out.println(".Z..");
                            escribir("...z...");
                            System.out.println("......Z...");
                            escribir("...z.....z..z");
                            System.out.println("......zZz............");
                            escribir("Pedazo siesta colega!!");
                            System.out.println("\n");
                            felicidad += 3;
                            energia += 3;

                        } else {
                            escribir(nombre + " está durmiendo y le acaricias");
                            System.out.println("\n");
                            escribir("AH!! SE HA ASUSTADO!!");
                            System.out.println("\n");
                            escribir("Ha hecho un mortal hacia atrás del susto");
                            System.out.println("\n");
                            escribir("Qué pena no haberlo grabado..");
                            System.out.println("\n");
                            felicidad++;
                        }
                        break;
                    // -------------------------------------------------------------------
                    case 5: // DUCHAR
                        System.out.println("Has elegido: --- Duchar ---");
                        System.out.println("\n");
                        escribir("OH NO!! " + nombre + " SE HA DADO CUENTA DE QUE LO QUIERES DUCHAR Y ESTÁ HUYENDO DE TI!!");
                        System.out.println("\n");
                        escribir("ATRÁPALO QUE ENSUCIARÁ TODA LA CASA!!!🏃‍🏃‍🏃");
                        escribir("💨💨💨💨💨");
                        System.out.println("💨💨💨💢💨💨💨💨💨💨💨💨💨");
                        escribir("💨💨💨💨💨💨💨💨");
                        System.out.println("💨💨💨💨💨💨💨💨💨💨");
                        System.out.println("💨💨💨💨💨💨💢💢💨💨💨💢💨💨💨");
                        escribir(".");
                        escribir(".");
                        escribir(".");
                        escribir(".");
                        escribir(".");
                        escribir(".");
                        escribir("......");
                        System.out.println("\n");

                        int suerte = random.nextInt(2); // tirar moneda de la suerte... chan chaaaan

                        if (suerte == 0) {
                            // LO ATRAPAS
                            escribir("LE ATRAPASTE SUUUU!!!");
                            System.out.println("🛁🛁🛁");
                            System.out.println("\n");
                            escribir(nombre + " quedó más limpio que una patena ✨✨✨, aunque no parece muy feliz..");
                            System.out.println("\n");
                            limpieza += 10;
                            felicidad -= 2;
                        } else {
                            // SE ESCAPA
                            escribir("Parece que " + nombre + " ha sido más veloz que tú y se ha escondido...");
                            escribir("Dudo que ahora le encuentres...");
                            escribir("Encima después de la persecución se ha ensuciado más aish...");
                            escribir("Tendrás que esperar para ducharle en otro momento");
                            System.out.println("\n");
                            limpieza -= 5;
                            felicidad += 3;
                        }
                        break;
                    // -------------------------------------------------------------------
                    case 6: // TIENDA
                        System.out.println("Has elegido: --- Tienda ---");
                        System.out.println("\n");
                        System.out.println("🛒 Bienvenido a la tienda! 🛒");

                        int op_tienda;
                        do {
                            System.out.println("\n");
                            System.out.println("💰 Tienes " + dinero + " monedas 💰");
                            System.out.println("======================");
                            System.out.println("1. Durum con EXTRA de carne y salsa blanca 🌯 - 15 💰 (x" + durum + ")");
                            System.out.println("2. Pastel de boda gigante 🎂 - 20 💰 (x" + pastel + ")");
                            System.out.println("3. Batido de proteínas 💪 - 10 💰 (x" + batido + ")");
                            System.out.println("4. Bravas con salsa rosa 🥔 - 8 💰 (x" + bravas + ")");
                            System.out.println("5. Un Petitsuis 🍓 - 5 💰 (x" + petitsuis + ")");
                            System.out.println("6. Una Monster ⚡ - 12 💰 (x" + monster + ")");
                            System.out.println("\n");
                            System.out.println("7. Salir de la tienda 🔙");
                            System.out.println("\n");

                            op_tienda = sc.nextInt();

                            switch (op_tienda) {
                                case 1:
                                    if (dinero >= 15) {
                                        dinero -= 15;
                                        durum++;
                                        System.out.println("Has comprado un Durum! 🌯");
                                    } else {
                                        System.out.println("No te llega el dinero... 💸");
                                    }
                                    break;
                                case 2:
                                    if (dinero >= 20) {
                                        dinero -= 20;
                                        pastel++;
                                        System.out.println("Has comprado un Pastel de boda gigante! 🎂");
                                    } else {
                                        System.out.println("No te llega el dinero... 💸");
                                    }
                                    break;
                                case 3:
                                    if (dinero >= 10) {
                                        dinero -= 10;
                                        batido++;
                                        System.out.println("Has comprado un Batido de proteínas! 💪");
                                    } else {
                                        System.out.println("No te llega el dinero... 💸");
                                    }
                                    break;
                                case 4:
                                    if (dinero >= 8) {
                                        dinero -= 8;
                                        bravas++;
                                        System.out.println("Has comprado unas Bravas con salsa rosa! 🥔");
                                    } else {
                                        System.out.println("No te llega el dinero... 💸");
                                    }
                                    break;
                                case 5:
                                    if (dinero >= 5) {
                                        dinero -= 5;
                                        petitsuis++;
                                        System.out.println("Has comprado un Petitsuis! 🍓");
                                    } else {
                                        System.out.println("No te llega el dinero... 💸");
                                    }
                                    break;
                                case 6:
                                    if (dinero >= 12) {
                                        dinero -= 12;
                                        monster++;
                                        System.out.println("Has comprado una Monster! ⚡");
                                    } else {
                                        System.out.println("No te llega el dinero... 💸");
                                    }
                                    break;
                                case 7:
                                    System.out.println("Gracias por tu visita! Vuelve pronto 👋");
                                    break;
                                default:
                                    System.out.println("Ese producto no existe!");
                                    break;
                            }
                        } while (op_tienda != 7);
                        break;
                    // -------------------------------------------------------------------
                    case 7: // ESTADO
                        System.out.println("Has elegido: --- Ver estado ---");
                        System.out.println("\n");
                        System.out.println("====== " + emoji + " " + nombre + " ======");
                        System.out.println("✨ | ⚡ Energía: " + energia + " | 🍔 Hambre: " + hambre + " | 😊 Felicidad: " + felicidad + " | 💰 Dinero: " + dinero + " | 🧼 Limpieza: " + limpieza + " | ✨");
                        System.out.println("\n");

                        if (energia <= 3 && hambre <= 3 && felicidad <= 3) {
                            escribir("Está en las últimas... Como no le hagas feliz amocha...💀");
                        } else if (felicidad > 7 && hambre > 4 && energia > 5) {
                            escribir("Feliz y activo ✨");
                        } else if (energia > 7 && hambre < 5) {
                            escribir("Está hiperactivo ⚡");
                        } else if (hambre < 4) {
                            escribir("Pero que se muere de hambre!! Dale algo de comer leñe!!");
                        } else if (energia < 4) {
                            escribir("Tiene mucho sueño, a mimir zZz");
                        } else if (felicidad < 4) {
                            escribir("Está triste, juega con él");
                        } else {
                            escribir("Está el chill jiji 🌈");
                        }
                        break;
                    // -------------------------------------------------------------------
                    case 8:// AUTODESTRUCCIÓN
                        System.out.println("Has elegido: --- Salir 💀❌---");
                        System.out.println("\n");
                        System.out.println("\n");
                        break;
                    default:
                        System.out.println("Opción no válida");
                        break;
                }

                if (hambre > 10) {
                    hambre = 10;
                }
                if (energia > 10) {
                    energia = 10;
                }
                if (felicidad > 10) {
                    felicidad = 10;
                }
                if (limpieza > 10) {
                    limpieza = 10;
                }

                if (hambre < 0) {
                    hambre = 0;
                }
                if (energia < 0) {
                    energia = 0;
                }
                if (felicidad < 0) {
                    felicidad = 0;
                }
                if (limpieza < 0) {
                    limpieza = 0;
                }
                if (dinero < 0) {
                    dinero = 0;
                }

                //HA MUERTO?
                if (energia == 0 || hambre == 0 || felicidad == 0) {
                    viva = false;
                    escribir("💀💀💀 " + emoji + " " + nombre + " ha muerto... 💀💀💀");
                }

                System.out.println("\n");
            } while (actividad != 8 && viva);

            //OTRA PARTIDA?
            otraPartida = false;
            if (!viva) {
                escribir("¿Quieres una nueva mascota? (Si/No)");
                String respuesta = sc.next();
                if (respuesta.equals("Si") || respuesta.equals("si")) {
                    otraPartida = true;
                }
            }

        } while (otraPartida);

        sc.close();
    }
    // esto también lo he buscado porque me daba rabia cómo salía en la terminal el texto entero de golpe
    public static void escribir(String texto) {
        int i = 0;
        while (i < texto.length()) {
            int letra = texto.codePointAt(i);
            System.out.print(new String(Character.toChars(letra)));
            i += Character.charCount(letra);
            try {
                Thread.sleep(60);
            } catch (InterruptedException e) {
            }
        }
        System.out.println();
    }

}