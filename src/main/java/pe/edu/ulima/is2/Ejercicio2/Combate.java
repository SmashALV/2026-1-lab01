package pe.edu.ulima.is2.Ejercicio2;
import java.util.List;
import java.util.Scanner;

// Combate.java - Sistema de combate entre personajes
public class Combate {
    private Personaje jugador1;
    private Personaje jugador2;
    private int turnoActual;
    private int turnosMaximos;
    
    // Constructor del combate
    public Combate(Personaje jugador1, Personaje jugador2) {
        this.jugador1 = jugador1;
        this.jugador2 = jugador2;
        this.turnoActual = 0;
        this.turnosMaximos = 50; // máximo 50 turnos por combate
    }
    
    // Mostrar estado actual de ambos jugadores
    public void mostrarEstado() {
        System.out.println("\n=== ESTADO DEL COMBATE - TURNO " + turnoActual + " ===");
        System.out.println("\n[" + jugador1.getNombre() + "]");
        System.out.println("  Vida: " + jugador1.getVida() + "/" + jugador1.getVidaMaxima());
        System.out.println("  Maná: " + jugador1.getMana() + "/" + jugador1.getManaMaximo());
        
        System.out.println("\n[" + jugador2.getNombre() + "]");
        System.out.println("  Vida: " + jugador2.getVida() + "/" + jugador2.getVidaMaxima());
        System.out.println("  Maná: " + jugador2.getMana() + "/" + jugador2.getManaMaximo());
    }
    
    // Simular un turno de combate
    public void simularTurno(Personaje atacante, Personaje defensor) {
        turnoActual++;
        System.out.println("\n--- TURNO " + turnoActual + " ---");
        System.out.println(atacante.getNombre() + " ataca a " + defensor.getNombre());
        
        // Regenerar vida y maná
        atacante.regenerar();
        
        // 60% probabilidad de ataque normal
        if (Math.random() < 0.6) {
            atacante.atacar(defensor);
            System.out.println("→ " + atacante.getNombre() + " realiza un ataque normal");
        } else {
            // 40% probabilidad de usar una habilidad aleatoria
            if (!atacante.getHabilidades().isEmpty()) {
                Habilidad habilidad = atacante.getHabilidades().get(
                    (int)(Math.random() * atacante.getHabilidades().size())
                );
                
                try {
                    atacante.usarHabilidad(habilidad, defensor);
                    System.out.println("→ " + atacante.getNombre() + " usa " + habilidad.getNombre());
                } catch (EnergiaInsuficiente e) {
                    System.out.println("→ " + e.getMessage());
                    atacante.atacar(defensor); // Ataque normal si no hay maná
                } catch (HabilidadNoDisponible e) {
                    System.out.println("→ " + e.getMessage());
                }
            } else {
                atacante.atacar(defensor);
                System.out.println("→ " + atacante.getNombre() + " realiza un ataque normal");
            }
        }
        
        mostrarEstado();
    }
    
    // Ejecutar el combate completo
    public void ejecutarCombate() {
        System.out.println("╔════════════════════════════════════════╗");
        System.out.println("║        INICIO DEL COMBATE              ║");
        System.out.println("╚════════════════════════════════════════╝");
        System.out.println(jugador1.getNombre() + " vs " + jugador2.getNombre());
        
        mostrarEstado();
        
        boolean combateEnCurso = true;
        while (combateEnCurso && turnoActual < turnosMaximos) {
            // Turno del jugador 1
            if (jugador2.getVida() <= 0) {
                combateEnCurso = false;
                break;
            }
            simularTurno(jugador1, jugador2);
            
            // Turno del jugador 2
            if (jugador1.getVida() <= 0) {
                combateEnCurso = false;
                break;
            }
            simularTurno(jugador2, jugador1);
        }
        
        // Mostrar resultado del combate
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║        FIN DEL COMBATE                 ║");
        System.out.println("╚════════════════════════════════════════╝");
        
        if (jugador1.getVida() > 0 && jugador2.getVida() <= 0) {
            System.out.println("\n🏆 ¡VICTORIA! " + jugador1.getNombre() + " ha ganado el combate");
        } else if (jugador2.getVida() > 0 && jugador1.getVida() <= 0) {
            System.out.println("\n🏆 ¡VICTORIA! " + jugador2.getNombre() + " ha ganado el combate");
        } else {
            System.out.println("\n⚖️ ¡EMPATE! Ambos personajes están debilitados");
        }
    }
    
    // Getters
    public Personaje getJugador1() {
        return jugador1;
    }
    
    public Personaje getJugador2() {
        return jugador2;
    }
    
    public int getTurnoActual() {
        return turnoActual;
    }
}
