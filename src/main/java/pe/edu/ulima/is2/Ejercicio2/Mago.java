package pe.edu.ulima.is2.Ejercicio2;

import java.util.List;
import java.util.ArrayList;

// Mago.java - Personaje mágico especializado en daño de área
public class Mago extends Personaje {
    private int inteligencia; // Stat adicional para poder mágico
    
    // Constructor simplificado para Mago
    public Mago(String nombre) {
        super(nombre, 80, 120, 1, 5, 15, 2, 5, 10, 30, new ArrayList<>());
        this.inteligencia = 20;
        inicializarHabilidades();
    }
    
    // Constructor completo para mayor flexibilidad
    public Mago(String nombre, int vida, int mana, int nivel, int defensafisica, int defensamagica, int regenvida, int regenmana, int danoFisico, int poderAbilidad, List<Habilidad> habilidades) {
        super(nombre, vida, mana, nivel, defensafisica, defensamagica, regenvida, regenmana, danoFisico, poderAbilidad, habilidades);
        this.inteligencia = 20;
    }
    
    // Inicializar habilidades únicas del Mago
    private void inicializarHabilidades() {
        // Habilidad 1: Bola de Fuego - Ataque mágico de área
        Habilidad bolaFuego = new Habilidad("Bola de Fuego", 2, 40, 45);
        
        // Habilidad 2: Barrera Mágica - Daño mágico con defensa mágica
        Habilidad barraMagica = new Habilidad("Barrera Mágica", 2, 25, 35);
        
        this.agregarHabilidad(bolaFuego);
        this.agregarHabilidad(barraMagica);
    }
    
    // Pasiva del Mago: regenera maná adicional cada turno
    public void regenerarManaExtra() {
        this.mana += 10;
        if (this.mana > this.ManaMaximo) {
            this.mana = this.ManaMaximo;
        }
    }
    
    @Override
    public void usarHabilidad(Habilidad habilidad, Personaje objetivo) 
        throws EnergiaInsuficiente, HabilidadNoDisponible {
        // Mago: aumenta el daño mágico en 25%
        Habilidad habilidadMejorada = new Habilidad(
            habilidad.getNombre(),
            habilidad.getTipo(),
            (int)(habilidad.getDano() * 1.25), // 25% más daño
            habilidad.getCostoMana()
        );
        super.usarHabilidad(habilidadMejorada, objetivo);
    }
}
