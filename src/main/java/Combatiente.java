public class Combatiente {

    private String nombre;
    private int vida;
    private int ataque;
    private int defensa;
    private String tipo;
    private Combatiente objetivo;

    public Combatiente(String nombre) {
        this.nombre = nombre;
        vida = 100;
        actualizar();
    }

    public int getVida() {
        return vida;
    }

    public String getNombre() {
        return nombre;
    }

    public Combatiente getObjetivo() {
        return objetivo;
    }

    public void actualizar () {
        int ataqueRandom = (int) (Math.random()*9 + 7);
        int defensaRandom = (int) (Math.random()*7 + 2);
        int tipoRandom =  (int) (Math.random()*3 + 1);

        switch (tipoRandom) {
            case 1:
            tipo = "Fire";
                break;
            case 2:
                tipo = "Agua";
                break;
            case 3:
                tipo = "Planta";
                break;
        }

        ataque = ataqueRandom;
        defensa = defensaRandom;
        objetivo = null;
    }

    public void elegirObjetivo (Combatiente posibleObjetivo1, Combatiente posibleObjetivo2) {
        if (tipo.equalsIgnoreCase("Fire")){
            if (posibleObjetivo1.tipo.equalsIgnoreCase("Planta")) {objetivo = posibleObjetivo1;}
            else if (posibleObjetivo2.tipo.equalsIgnoreCase("Planta")) {objetivo = posibleObjetivo2;}
        } else if (tipo.equalsIgnoreCase("Planta")) {
            if (posibleObjetivo1.tipo.equalsIgnoreCase("Agua")) {objetivo = posibleObjetivo1;}
            else if (posibleObjetivo2.tipo.equalsIgnoreCase("Agua")) {objetivo = posibleObjetivo2;}
        } else if (tipo.equalsIgnoreCase("Agua")) {
            if (posibleObjetivo1.tipo.equalsIgnoreCase("Fire")) {objetivo = posibleObjetivo1;}
            else if (posibleObjetivo2.tipo.equalsIgnoreCase("Fire")) {objetivo = posibleObjetivo2;}
        }
    }

    public void atacar () {
        int dano = 0;

        if (objetivo != null && vida > 0) {
            dano = ataque - objetivo.defensa;
        }

        if (dano > 0) {
            objetivo.vida -= dano;
            if (objetivo.vida < 0) {objetivo.vida = 0;}
        }
    }

    public String toString () {
        String s = "";
        s = "Nombre: " + nombre;
        s += "\tVida: " + vida ;
        s += "\tAtaque: " + ataque;
        s += "\tDefensa: " + defensa;
        s += "\tTipo: " + tipo;
        if (objetivo != null) {
            s += "\tObjetivo: " + objetivo.nombre;
        } else {
            s += "\tObjetivo: No hay";
        }
        return s;
    }

    public static void main(String[] args) {
        Combatiente c1 = new Combatiente("Ryu");
        System.out.println(c1);
        Combatiente c2 = new Combatiente("Ken");
        System.out.println(c2);
        Combatiente c3 = new Combatiente("Goku");
        System.out.println(c3);
        c1.elegirObjetivo(c2, c3);
        c1.atacar();
        if (c1.getObjetivo() == null) {
            System.out.println(c1.getNombre() + " no tiene objetivo asignado.");
        } else {
            System.out.println("Después del ataque de " + c1.getNombre() + " a " + c1.getObjetivo().getNombre());
            System.out.println(c1);
            System.out.println(c1.getObjetivo());
        }
    }
}

