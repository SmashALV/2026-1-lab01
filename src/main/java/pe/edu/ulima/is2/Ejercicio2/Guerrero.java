package pe.edu.ulima.is2.Ejercicio2;

import java.util.List;
import java.util.ArrayList;


// Guerrero.java - Personaje ofensivo y defensivo
public class Guerrero extends Personaje {
    private int arma; // Bonificación de ataque
    
    // Constructor simplificado para Guerrero
    public Guerrero(String nombre) {
        super(nombre, 120, 50, 1, 20, 5, 5, 2, 25, 10, new ArrayList<>());
        this.arma = 10;
        inicializarHabilidades();
    }
    
    // Constructor completo para mayor flexibilidad
    public Guerrero(String nombre, int vida, int mana, int nivel, int defensafisica, int defensamagica, int regenvida, int regenmana, int danoFisico, int poderAbilidad, List<Habilidad> habilidades) {
        super(nombre, vida, mana, nivel, defensafisica, defensamagica, regenvida, regenmana, danoFisico, poderAbilidad, habilidades);
        this.arma = 10;
    }
    
    // Inicializar habilidades únicas del Guerrero
    private void inicializarHabilidades() {
        // Habilidad 1: Golpe Devastador - Ataque físico potente
        Habilidad golpeDevastador = new Habilidad("Golpe Devastador", 1, 35, 30);
        
        // Habilidad 2: Escudo de Represalia - Daño con resistencia (daño verdadero)
        Habilidad escudoRepresalia = new Habilidad("Escudo de Represalia", 3, 20, 25);
        
        this.agregarHabilidad(golpeDevastador);
        this.agregarHabilidad(escudoRepresalia);
    }

    @Override
    public void usarHabilidad(Habilidad habilidad, Personaje objetivo) 
        throws EnergiaInsuficiente, HabilidadNoDisponible {
        // Guerrero: aumenta el daño físico en 20%
        Habilidad habilidadMejorada = new Habilidad(
            habilidad.getNombre(),
            habilidad.getTipo(),
            (int)(habilidad.getDano() * 1.2), // 20% más daño
            habilidad.getCostoMana()
        );
        super.usarHabilidad(habilidadMejorada, objetivo);
    }
}
