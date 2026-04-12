# Sistema de Combate RPG - Ejercicio 2

Un sistema de combate basado en **League of Legends** implementado en Java, utilizando **herencia**, **polimorfismo** y **excepciones personalizadas**.

## 🎮 Características Principales

### ✅ Implementado
- **Herencia**: Tres subclases de `Personaje` (Guerrero, Mago, Arquero)
- **Polimorfismo**: Cada clase sobrescribe `usarHabilidad()` con bonificaciones únicas
- **Genericidad**: Listas dinámicas de `Habilidad`
- **Excepciones**: `EnergiaInsuficiente` y `HabilidadNoDisponible`
- **Sistema de Combate**: Turnos alternados, ataques aleatorios, regeneración
- **3 Tipos de Daño**: Físico (1), Mágico (2), Verdadero (3)

### 📊 Clases y Estructura

```
Personaje (Clase Base)
├── Guerrero
│   ├── Vida máxima: 120
│   ├── Maná: 50
│   ├── Defensa Física: 20
│   ├── Bonificación: +20% daño en habilidades
│   └── Habilidades:
│       ├── Golpe Devastador (Físico, 35 daño, 30 maná)
│       └── Escudo de Represalia (Verdadero, 20 daño, 25 maná)
│
├── Mago
│   ├── Vida máxima: 80
│   ├── Maná: 120
│   ├── Defensa Mágica: 15
│   ├── Bonificación: +25% daño en habilidades
│   └── Habilidades:
│       ├── Bola de Fuego (Mágico, 40 daño, 45 maná)
│       └── Barrera Mágica (Mágico, 25 daño, 35 maná)
│
└── Arquero
    ├── Vida máxima: 95
    ├── Maná: 70
    ├── Defensa Física: 10
    ├── Bonificación: +18% daño en habilidades
    └── Habilidades:
        ├── Lluvia de Flechas (Físico, 32 daño, 35 maná)
        └── Disparo Perforante (Verdadero, 28 daño, 40 maná)
```

## 🚀 Cómo Ejecutar

### Compilar
```bash
cd /workspaces/2026-1-lab01
javac -d . src/main/java/pe/edu/ulima/is2/Ejercicio2/*.java
```

### Ejecutar
```bash
java pe.edu.ulima.is2.Ejercicio2.Main
```

## 🎯 Ejemplo de Salida

```
╔════════════════════════════════════════╗
║        INICIO DEL COMBATE              ║
╚════════════════════════════════════════╝
Garen (Guerrero) vs Ahri (Maga)

=== ESTADO DEL COMBATE - TURNO 0 ===
[Garen (Guerrero)]
  Vida: 120/120
  Maná: 50/50

[Ahri (Maga)]
  Vida: 80/80
  Maná: 120/120

--- TURNO 1 ---
Garen (Guerrero) ataca a Ahri (Maga)
→ Garen (Guerrero) usa Golpe Devastador

=== ESTADO DEL COMBATE - TURNO 1 ===
[Garen (Guerrero)]
  Vida: 120/120
  Maná: 20/50

[Ahri (Maga)]
  Vida: 25/80
  Maná: 120/120
```

## 🎓 Conceptos de POO Aplicados

### 1. **Herencia**
```java
public class Guerrero extends Personaje { ... }
public class Mago extends Personaje { ... }
public class Arquero extends Personaje { ... }
```

### 2. **Polimorfismo**
```java
@Override
public void usarHabilidad(Habilidad habilidad, Personaje objetivo) 
    throws EnergiaInsuficiente, HabilidadNoDisponible {
    // Cada subclase aumenta daño diferente
    Habilidad habilidadMejorada = new Habilidad(
        habilidad.getNombre(),
        habilidad.getTipo(),
        (int)(habilidad.getDano() * 1.20), // Guerrero: 20%
        habilidad.getCostoMana()
    );
    super.usarHabilidad(habilidadMejorada, objetivo);
}
```

### 3. **Genericidad (Colecciones)**
```java
List<Habilidad> habilidades = new ArrayList<>();
```

### 4. **Excepciones Personalizadas**
```java
if(!tieneHabilidad) {
    throw new HabilidadNoDisponible("No tienes esta habilidad.");
}
if(this.mana < habilidad.getCostoMana()) {
    throw new EnergiaInsuficiente("No tienes suficiente maná.");
}
```

## 📈 Mejoras Futuras (Roadmap)

### Fase 1 (CRÍTICO) 🔥
- [ ] Sistema de **Cooldowns** para habilidades
- [ ] **Rango de ataque** (melee vs ranged)
- [ ] **Escala de daño** (AP/AD - Attack Power/Ability Power)

### Fase 2 (IMPORTANTE) 📌
- [ ] **Efectos de Estado** (Stun, Slow, Root)
- [ ] **Armadura mejorada** (fórmula LoL: 100/(100+armadura))
- [ ] **Sistema de Items** para equipar
- [ ] **Pasivas únicas** por personaje

### Fase 3 (OPCIONAL) 🟢
- [ ] **Velocidad de Ataque** variable
- [ ] **Niveles de Habilidad** (upgrades 1-5)
- [ ] **Experiencia y Subniveles**
- [ ] **Equipos (5v5)**

## 📝 Detalles del Sistema

### Sistema de Daño

| Tipo | Descripción | Defensa Aplicada |
|------|-------------|-----------------|
| 1 (Físico) | Daño normal | Defensa Física |
| 2 (Mágico) | Daño mágico | Defensa Mágica |
| 3 (Verdadero) | Ignora armadura | Ninguna |

### Regeneración

Cada turno:
- Vida regenerada = `regenvida` (capped a `vidaMaxima`)
- Maná regenerado = `regenmana` (capped a `ManaMaximo`)

### Probabilidades de Acción

- **60%**: Ataque normal
- **40%**: Usar habilidad aleatoria (si hay maná suficiente)

## 🔧 Archivos Principales

```
src/main/java/pe/edu/ulima/is2/Ejercicio2/
├── Personaje.java           # Clase base
├── Guerrero.java            # Subclase ofensiva-defensiva
├── Mago.java                # Subclase mágica
├── Arquero.java             # Subclase física-ágil
├── Habilidad.java           # Datos de habilidades
├── Combate.java             # Lógica de combate
├── EnergiaInsuficiente.java # Excepción personalizada
├── HabilidadNoDisponible.java # Excepción personalizada
└── Main.java                # Punto de entrada (3 combates)
```

## 👨‍💻 Autor

Desarrollado como parte de la práctica de **Ingeniería de Software II**  
Universidad de Lima - 2026

## 📚 Referencias

- [League of Legends Wiki](https://leagueoflegends.fandom.com/)
- [Java Documentation](https://docs.oracle.com/javase/tutorial/)
- Conceptos de POO: Herencia, Polimorfismo, Excepciones, Genericidad
