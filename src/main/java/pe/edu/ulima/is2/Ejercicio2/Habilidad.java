package pe.edu.ulima.is2.Ejercicio2;

    public class Habilidad {
        private String nombre;
        private int tipo; // 1: ataque fisico , 2: ataque mágico, 3: daño verdadero (ignora armadura)
        private int dano;
        private int CostoMana;

        public Habilidad(String nombre, int tipo, int dano, int costoMana) {
            this.nombre = nombre;
            this.tipo = tipo;
            this.dano = dano;
            CostoMana = costoMana;
        }

        public String getNombre() {
            return nombre;
        }

        public void setNombre(String nombre) {
            this.nombre = nombre;
        }

        public int getTipo() {
            return tipo;
        }

        public void setTipo(int tipo) {
            this.tipo = tipo;
        }

        public int getDano() {
            return dano;
        }

        public void setDano(int dano) {
            this.dano = dano;
        }

        public int getCostoMana() {
            return CostoMana;
        }

        public void setCostoMana(int costoMana) {
            CostoMana = costoMana;
        }
        
    }
