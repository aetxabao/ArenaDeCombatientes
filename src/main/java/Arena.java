public class Arena {

    private Combatiente combatiente1;
    private Combatiente combatiente2;
    private Combatiente combatiente3;

    public Arena(String nombreCombatiente1, String nombreCombatiente2, String nombreCombatiente3) {
        combatiente1 = new Combatiente(nombreCombatiente1);
        combatiente2 = new Combatiente(nombreCombatiente2);
        combatiente3 = new Combatiente(nombreCombatiente3);
    }

    public void realizarRonda () {
        elegirObjetivo();
        realizarAtaques();
        actualizarCombatientes();
    }

    public void elegirObjetivo() {
        combatiente1.elegirObjetivo(combatiente2,combatiente3);
        combatiente2.elegirObjetivo(combatiente1,combatiente3);
        combatiente3.elegirObjetivo(combatiente1,combatiente2);
    }

    public void realizarAtaques () {
        combatiente1.atacar();
        combatiente2.atacar();
        combatiente3.atacar();
    }

    public void actualizarCombatientes () {
        combatiente1.actualizar();
        combatiente2.actualizar();
        combatiente3.actualizar();
    }

    public String toString () {
        Combatiente combatientePrimero, combatienteSegundo, combatienteTercero;

        if (combatiente1.getVida() > combatiente2.getVida() && combatiente2.getVida() > combatiente3.getVida()) {
            combatientePrimero = combatiente1;
            combatienteSegundo = combatiente2;
            combatienteTercero = combatiente3;
        } else if (combatiente1.getVida() > combatiente3.getVida() && combatiente3.getVida() > combatiente2.getVida()) {
            combatientePrimero = combatiente1;
            combatienteSegundo = combatiente3;
            combatienteTercero = combatiente2;
        } else if (combatiente2.getVida() > combatiente1.getVida() && combatiente1.getVida() > combatiente3.getVida()) {
            combatientePrimero = combatiente2;
            combatienteSegundo = combatiente1;
            combatienteTercero = combatiente3;
        } else if (combatiente2.getVida() > combatiente3.getVida() && combatiente3.getVida() > combatiente1.getVida()) {
            combatientePrimero = combatiente2;
            combatienteSegundo = combatiente3;
            combatienteTercero = combatiente1;
        } else if (combatiente3.getVida() > combatiente1.getVida() && combatiente1.getVida() > combatiente2.getVida()) {
            combatientePrimero = combatiente3;
            combatienteSegundo = combatiente1;
            combatienteTercero = combatiente2;
        } else {
            combatientePrimero = combatiente3;
            combatienteSegundo = combatiente2;
            combatienteTercero = combatiente1;
        }

        String s = "==== PODIO ====\n";
        s += "1º " + combatientePrimero.getNombre() + " (" + combatientePrimero.getVida() + ")\n";
        s += "2º " + combatienteSegundo.getNombre() + " (" + combatienteSegundo.getVida()+ ")\n";
        s += "3º " + combatienteTercero.getNombre() + " (" + combatienteTercero.getVida()+ ")\n";
        s += "===============";
        return s;
    }
}
