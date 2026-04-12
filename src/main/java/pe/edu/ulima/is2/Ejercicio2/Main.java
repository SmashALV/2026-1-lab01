package pe.edu.ulima.is2.Ejercicio2;

public class Main {
    public static void main(String[] args) {
        System.out.println("╔════════════════════════════════════════════════════════════╗");
        System.out.println("║           SISTEMA DE COMBATE RPG - LEAGUE OF LEGENDS        ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝\n");
        
        // Crear personajes de diferentes clases
        Guerrero garen = new Guerrero("Garen (Guerrero)");
        Mago ahri = new Mago("Ahri (Maga)");
        Arquero ashe = new Arquero("Ashe (Arquera)");
        
        // Mostrar estadísticas iniciales
        System.out.println("=== ESTADÍSTICAS INICIALES ===\n");
        System.out.println("--- " + garen.getNombre() + " ---");
        garen.mostrarEstadisticas();
        
        System.out.println("\n--- " + ahri.getNombre() + " ---");
        ahri.mostrarEstadisticas();
        
        System.out.println("\n--- " + ashe.getNombre() + " ---");
        ashe.mostrarEstadisticas();
        
        // ============================================
        // COMBATE 1: GUERRERO vs MAGO
        // ============================================
        System.out.println("\n\n╔════════════════════════════════════════════════════════════╗");
        System.out.println("║                    COMBATE 1: GUERRERO VS MAGO              ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝");
        
        Combate combate1 = new Combate(garen, ahri);
        combate1.ejecutarCombate();
        
        // ============================================
        // COMBATE 2: ARQUERA vs GUERRERO (nueva instancia)
        // ============================================
        System.out.println("\n\n╔════════════════════════════════════════════════════════════╗");
        System.out.println("║                 COMBATE 2: ARQUERA VS GUERRERO              ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝");
        
        // Crear nuevas instancias para el segundo combate
        Guerrero darius = new Guerrero("Darius (Guerrero)");
        Arquero asheNueva = new Arquero("Ashe (Arquera)");
        
        Combate combate2 = new Combate(asheNueva, darius);
        combate2.ejecutarCombate();
        
        // ============================================
        // COMBATE 3: MAGO vs ARQUERA
        // ============================================
        System.out.println("\n\n╔════════════════════════════════════════════════════════════╗");
        System.out.println("║                  COMBATE 3: MAGO VS ARQUERA                 ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝");
        
        Mago ahriNueva = new Mago("Ahri (Maga)");
        Arquero varusArquero = new Arquero("Varus (Arquero)");
        
        Combate combate3 = new Combate(ahriNueva, varusArquero);
        combate3.ejecutarCombate();
        
        System.out.println("\n\n╔════════════════════════════════════════════════════════════╗");
        System.out.println("║                    FIN DE LOS COMBATES                      ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝");
    }
}
