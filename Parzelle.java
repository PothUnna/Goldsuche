/**
 * Repräsentiert eine Parzelle, die mehrere {@link Erdschicht}-Objekte in einem
 * {@link Stack} verwaltet. Die Parzelle kann von oben abgegraben werden; die
 * Klasse verfolgt dabei die maximale und die aktuell verbleibende
 * Abbautiefe.
 */
public class Parzelle {

    /** Stapel der Erdschichten (oberste Schicht ist Kopf des Stacks). */
    private Stack<Erdschicht> schichten;

    /** Aktuell noch verfügbare Abbautiefe (wird bei Abbauen reduziert). */
    private double aktuelleAbbautiefe;

    /** Summe aller Dicken der zu Beginn vorhandenen Schichten. */
    private double maximaleAbbautiefe;

    /**
     * Erzeugt eine Parzelle aus dem übergebenen Stapel von Erdschichten.
     * Die maximale und die aktuelle Abbautiefe werden aus den Dicken der
     * Schichten berechnet. Falls `pSchichten` null ist, wird ein leerer
     * Stapel verwendet.
     *
     * @param pSchichten Stapel mit {@link Erdschicht}-Objekten (oberste Schicht
     *                   oben)
     */
    public Parzelle(Stack<Erdschicht> pSchichten) {
        // Annahme: pSchichten kann null sein, dann erzeugen wir einen leeren Stack
        Stack<Erdschicht> source;
        if (pSchichten == null) {
            source = new Stack<Erdschicht>();
        } else {
            source = pSchichten;
        }

        // Berechne maximale Abbautiefe ohne den Stack dauerhaft zu verändern
        double sum = 0.0;
        Stack<Erdschicht> temp = new Stack<Erdschicht>();
        while (!source.isEmpty()) {
            Erdschicht top = source.top();
            if (top != null && top.gibDicke() > 0.0) {
                sum += top.gibDicke();
            }
            temp.push(top);
            source.pop();
        }
        while (!temp.isEmpty()) {
            source.push(temp.top());
            temp.pop();
        }

        this.schichten = source;
        this.maximaleAbbautiefe = sum;
        this.aktuelleAbbautiefe = sum;
    }

    /**
     * Liefert die aktuell verbleibende Abbautiefe der Parzelle.
     *
     * @return verbleibende Abbautiefe (>= 0)
     */
    public double gibtAktuelleAbbautiefe() {
        return aktuelleAbbautiefe;
    }

    /**
     * Liefert die maximale Abbautiefe der Parzelle (Summe der Dicken aller
     * Erdschichten zu Beginn).
     *
     * @return maximale Abbautiefe (> 0, falls Schichten vorhanden)
     */
    public double gibMaximaleAbbautiefe() {
        return maximaleAbbautiefe;
    }

    /**
     * Baut bis zu `pDicke` von der obersten Erdschicht ab. Es kann nie mehr
     * Material entnommen werden, als die oberste Schicht enthält. Die Methode
     * liefert eine neue {@link Erdschicht}, die den entnommenen Anteil
     * repräsentiert (Dicke = entnommene Dicke). Falls `pDicke` &lt;= 0 oder
     * keine Schichten vorhanden sind, wird `null` zurückgegeben.
     *
     * Die interne `aktuelleAbbautiefe` wird um die tatsächlich entnommene
     * Dicke reduziert.
     *
     * @param pDicke gewünschte Abbaudicke (positiv)
     * @return entnommene {@link Erdschicht} oder `null`
     */
    public Erdschicht baueAb(double pDicke) {
        if (pDicke <= 0) {
            return null;
        }

        // skip empty (zero-thickness) layers
        while (!schichten.isEmpty() && schichten.top() != null && schichten.top().gibDicke() <= 0.0) {
            schichten.pop();
        }

        if (schichten.isEmpty()) {
            return null;
        }

        Erdschicht oben = schichten.top();
        double available = oben.gibDicke();
        double removed = Math.min(pDicke, available);

        // create the removed portion
        Erdschicht entnommen = new Erdschicht(oben.gibSorte(), removed, oben.gibGoldanteil());

        // update the top layer to remaining thickness
        schichten.pop();
        double remaining = available - removed;
        if (remaining > 0.0) {
            Erdschicht rest = new Erdschicht(oben.gibSorte(), remaining, oben.gibGoldanteil());
            schichten.push(rest);
        }

        // aktualisiere aktuelle Abbautiefe
        aktuelleAbbautiefe = Math.max(0.0, aktuelleAbbautiefe - removed);

        return entnommen;
    }

    /**
     * Liefert die aktuell oberste {@link Erdschicht} oder null, falls keine
     * Schichten vorhanden sind. Schichten mit Dicke &lt;= 0 werden dabei
     * übersprungen.
     *
     * @return oberste Erdschicht oder null
     */
    public Erdschicht gibObereErdschicht() {
        // skip empty layers
        Stack<Erdschicht> temp = new Stack<Erdschicht>();
        Erdschicht result = null;
        while (!schichten.isEmpty()) {
            Erdschicht top = schichten.top();
            temp.push(top);
            schichten.pop();
            if (top != null && top.gibDicke() > 0.0) {
                result = top;
                break;
            }
        }
        while (!temp.isEmpty()) {
            schichten.push(temp.top());
            temp.pop();
        }
        return result;
    }

    /**
     * Liefert eine Liste aller Schichten von oben nach unten (oberste zuerst).
     * Die interne Struktur des Stacks bleibt unverändert.
     *
     * @return Liste der {@link Erdschicht}-Objekte (oberste zuerst)
     */
    public java.util.List<Erdschicht> gibAlleSchichten() {
        java.util.List<Erdschicht> list = new java.util.ArrayList<>();
        Stack<Erdschicht> temp = new Stack<Erdschicht>();
        while (!schichten.isEmpty()) {
            Erdschicht top = schichten.top();
            temp.push(top);
            schichten.pop();
        }
        while (!temp.isEmpty()) {
            Erdschicht e = temp.top();
            list.add(e);
            schichten.push(e);
            temp.pop();
        }
        return list;
    }

}
