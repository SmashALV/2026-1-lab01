package pe.edu.ulima.is2.Ejercicio2;

import java.util.List;
import java.util.ArrayList;

// Arquero.java - Personaje agil especializado en daño de precisión
public class Arquero extends Personaje {
    private int agilidad; // Stat adicional para velocidad de ataque
    private double velocidadAtaque; // Multiplicador de ataque por turno
    
    // Constructor simplificado para Arquero
    public Arquero(String nombre) {
        super(nombre, 95, 70, 1, 10, 8, 3, 3, 28, 15, new ArrayList<>());
        this.agilidad = 18;
        this.velocidadAtaque = 1.15; // 15% ataque adicional por turno
        inicializarHabilidades();
    }
    
    // Constructor completo para mayor flexibilidad
    public Arquero(String nombre, int vida, int mana, int nivel, int defensafisica, int defensamagica, int regenvida, int regenmana, int danoFisico, int poderAbilidad, List<Habilidad> habilidades) {
        super(nombre, vida, mana, nivel, defensafisica, defensamagica, regenvida, regenmana, danoFisico, poderAbilidad, habilidades);
        this.agilidad = 18;
        this.velocidadAtaque = 1.15;
    }
    
    // Inicializar habilidades únicas del Arquero
    private void inicializarHabilidades() {
        // Habilidad 1: Lluvia de Flechas - Ataque físico rápido
        Habilidad lluviaFlechas = new Habilidad("Lluvia de Flechas", 1, 32, 35);
        
        // Habilidad 2: Disparo Perforante - Daño físico ignorando defensa
        Habilidad disparoPerforante = new Habilidad("Disparo Perforante", 3, 28, 40);
        
        this.agregarHabilidad(lluviaFlechas);
        this.agregarHabilidad(disparoPerforante);
    }
    
    // Pasiva del Arquero: ataque mejorado por agilidad
    public void atacarMejorado(Personaje objetivo) {
        int danioMejorado = (int)(this.DanoFisico * velocidadAtaque);
        int danioFinal = danioMejorado - objetivo.getDefensafisica();
        if (danioFinal < 0) {
            danioFinal = 0;
        }
        objetivo.recibirDanio(danioFinal, 1);
    }
    
    @Override
    public void usarHabilidad(Habilidad habilidad, Personaje objetivo) 
        throws EnergiaInsuficiente, HabilidadNoDisponible {
        // Arquero: aumenta el daño físico en 18%
        Habilidad habilidadMejorada = new Habilidad(
            habilidad.getNombre(),
            habilidad.getTipo(),
            (int)(habilidad.getDano() * 1.18), // 18% más daño
            habilidad.getCostoMana()
        );
        super.usarHabilidad(habilidadMejorada, objetivo);
    }
}
