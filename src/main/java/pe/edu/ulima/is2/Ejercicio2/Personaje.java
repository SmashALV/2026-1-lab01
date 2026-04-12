package pe.edu.ulima.is2.Ejercicio2;


import java.util.List;
import java.util.ArrayList;

public class Personaje {
    protected String nombre;
    protected int vida;
    protected int mana;
    protected int nivel;
    protected int defensafisica;
    protected int defensamagica;
    protected int regenvida;
    protected int regenmana;
    protected int vidaMaxima; // vida máxima del personaje
    protected int ManaMaximo; // maná máximo del personaje
    protected int DanoFisico; // ataque fisico
    protected int PoderAbilidad; //  ataque magico
    protected List<Habilidad> habilidades; // lista de habilidades del personaje

    //Recordar que es una clase abstracta 
    public Personaje(String nombre, int vida, int mana, int nivel, int defensafisica, int defensamagica, int regenvida, int regenmana, int danoFisico, int poderAbilidad, List<Habilidad> habilidades) {
        this.nombre = nombre;
        this.vida = vida;
        this.mana = mana;
        this.nivel = nivel;
        this.defensafisica = defensafisica;
        this.defensamagica = defensamagica;
        this.regenvida = regenvida;
        this.regenmana = regenmana;
        this.vidaMaxima = vida;
        this.ManaMaximo = mana;
        this.DanoFisico = danoFisico;
        this.PoderAbilidad = poderAbilidad;
        this.habilidades = habilidades;
    }

    public void agregarHabilidad(Habilidad habilidad) {
        habilidades.add(habilidad); // agregar una habilidad a la lista
    }

    //Getters y Setters

    public int getDanoFisico() {
        return DanoFisico;
    }

    public void setDanoFisico(int danoFisico) {
        DanoFisico = danoFisico;
    }

    public int getPoderAbilidad() {
        return PoderAbilidad;
    }

    public void setPoderAbilidad(int poderAbilidad) {
        PoderAbilidad = poderAbilidad;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getVida() {
        return vida;
    }

    public void setVida(int vida) {
        this.vida = vida;
    }

    public int getMana() {
        return mana;
    }

    public void setMana(int mana) {
        this.mana = mana;
    }

    public int getNivel() {
        return nivel;
    }

    public void setNivel(int nivel) {
        this.nivel = nivel;
    }

    public int getDefensafisica() {
        return defensafisica;
    }

    public void setDefensafisica(int defensafisica) {
        this.defensafisica = defensafisica;
    }

    public int getDefensamagica() {
        return defensamagica;
    }

    public void setDefensamagica(int defensamagica) {
        this.defensamagica = defensamagica;
    }

    public int getRegenvida() {
        return regenvida;
    }

    public void setRegenvida(int regenvida) {
        this.regenvida = regenvida;
    }

    public int getRegenmana() {
        return regenmana;
    }

    public void setRegenmana(int regenmana) {
        this.regenmana = regenmana;
    }

    public int getVidaMaxima() {
        return vidaMaxima;
    }

    public void setVidaMaxima(int vidaMaxima) {
        this.vidaMaxima = vidaMaxima;
    }

    public int getManaMaximo() {
        return ManaMaximo;
    }

    public void setManaMaximo(int manaMaximo) {
        ManaMaximo = manaMaximo;
    }

    public List<Habilidad> getHabilidades() {
        return habilidades;
    }

    public void setHabilidades(List<Habilidad> habilidades) {
        this.habilidades = habilidades;
    }

    // Métodos y Funciones
    // Recarga de mana y vida cada turno , además que la regeneración de vida y maná
    // no sobrepase el límite máximo de vida y maná respectivamente
    public void regenerar(){
        this.vida += this.regenvida;
        this.mana += this.regenmana;
        if (this.vida > this.vidaMaxima) {
            this.vida = this.vidaMaxima; // Limitar la vida a un máximo de 100
        }
        if (this.mana > this.ManaMaximo) {
            this.mana = this.ManaMaximo; // Limitar el maná a un máximo de 100
        }
    }

    // Método para recibir daño, considerando la defensa física y mágica
    public void recibirDanio(int danio, int tipo){
        int danioFinal = danio;
        if (tipo == 1) { // ataque físico}
            danioFinal -= this.defensafisica; // reducir el daño por la defensa física
        } else if (tipo == 2) { // ataque mágico
            danioFinal -= this.defensamagica; // reducir el daño por la defensa mágica
        }
        else if (tipo == 3) { // daño verdadero
            danioFinal = danio; // el daño verdadero ignora la defensa
        }
        this.vida -= danioFinal; // reducir la vida del personaje por el daño final
        if (this.vida < 0) {
            this.vida = 0; // limitar la vida a un mínimo de 0
        }
    }

    // Metodo para usar una habilidad, considerando el costo de maná y
    // el tipo de daño
    public void usarHabilidad(Habilidad habilidad, Personaje objetivo) 
            throws EnergiaInsuficiente, HabilidadNoDisponible {
        
        // Verificar si el personaje tiene la habilidad en su lista (comparando por nombre)
        boolean tieneHabilidad = false;
        for (Habilidad h : this.habilidades) {
            if (h.getNombre().equals(habilidad.getNombre())) {
                tieneHabilidad = true;
                break;
            }
        }
        
        if(!tieneHabilidad) {
            throw new HabilidadNoDisponible("No tienes esta habilidad.");
        }
        
        // Verificar si el personaje tiene suficiente maná
        if(this.mana < habilidad.getCostoMana()) {
            throw new EnergiaInsuficiente("No tienes suficiente maná para usar esta habilidad.");
        }
        
        // Si llegamos aquí, aplicar la habilidad
        this.mana -= habilidad.getCostoMana();
        objetivo.recibirDanio(habilidad.getDano(), habilidad.getTipo());
    }

    // Método para subir de nivel, aumentando las estadísticas del personaje
    public void subirNivel(){
        this.nivel += 1; // aumentar el nivel del personaje
        this.vidaMaxima += 10; // aumentar la vida máxima en 10 por cada nivel
        this.ManaMaximo += 5; // aumentar el maná máximo en 5 por cada nivel
        this.defensafisica += 2; // aumentar la defensa física en 2
        this.defensamagica += 2; // aumentar la defensa mágica en 2
        this.regenvida += 1; // aumentar la regeneración de vida en 1
        this.regenmana += 1; // aumentar la regeneración de maná en 1
        this.vida = this.vidaMaxima; // restaurar la vida al máximo al subir de nivel
        this.mana = this.ManaMaximo; // restaurar el maná al máximo al subir de nivel
    }

    // Método para mostrar las estadísticas del personaje
    public void mostrarEstadisticas(){
        System.out.println("Nombre: " + this.nombre);
        System.out.println("Nivel: " + this.nivel);
        System.out.println("Vida: " + this.vida + "/" + this.vidaMaxima);
        System.out.println("Maná: " + this.mana + "/" + this.ManaMaximo);
        System.out.println("Defensa Física: " + this.defensafisica);
        System.out.println("Defensa Mágica: " + this.defensamagica);
        System.out.println("Regeneración de Vida: " + this.regenvida);
        System.out.println("Regeneración de Maná: " + this.regenmana);
        System.out.println("Habilidades:");
        for (Habilidad habilidad : habilidades) {
            System.out.println("- " + habilidad.getNombre() + " (Daño: " + habilidad.getDano() + ", Costo de Maná: " + habilidad.getCostoMana() + ", Tipo: " + habilidad.getTipo() + ")");
        }
    }

    // Método para atacar a otro personaje usando daño fisico
    public void atacar(Personaje objetivo){
        int danioFinal = this.DanoFisico - objetivo.getDefensafisica(); // calcular el daño final considerando la defensa física del objetivo
        if (danioFinal < 0) {
            danioFinal = 0; // limitar el daño a un mínimo de 0
        }
        objetivo.recibirDanio(danioFinal, 1); // aplicar el daño al objetivo considerando que es un ataque físico (tipo 1)
    }

    // Método para curar al personaje, considerando la regeneración de vida
    public void curar(){
        this.vida += this.regenvida; // aumentar la vida del personaje por la regeneración de vida
        if (this.vida > this.vidaMaxima) {
            this.vida = this.vidaMaxima; // limitar la vida a la vida máxima
        }
    }
    // Método para restaurar el maná del personaje, considerando la regeneración de maná
    public void restaurarMana(){
        this.mana += this.regenmana; // aumentar el maná del personaje por la regeneración de maná
        if (this.mana > this.ManaMaximo) {
            this.mana = this.ManaMaximo; // limitar el maná al maná máximo
        }
    }

}

