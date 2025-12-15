/**
 * Minimaler Starter zum Demonstrieren der Darstellung. Erzeugt einen kleinen
 * Claim mit Beispiel-Schichten.
 */
public class Main {
    public static void main(String[] args) {
        // Beispiel-Claim 4x4
        Parzelle[][] grid = new Parzelle[4][4];

        for (int r = 0; r < 4; r++) {
            for (int c = 0; c < 4; c++) {
                Stack<Erdschicht> st = new Stack<>();
                // oberste Schicht variiert
                st.push(new Erdschicht((c % 2 == 0) ? "Sand" : "Humus", 0.5 + r * 0.2, 0.01));
                st.push(new Erdschicht("Lehm", 1.0 + c * 0.3, 0.005));
                st.push(new Erdschicht("Ton", 0.8, 0.002));
                grid[r][c] = new Parzelle(st);
            }
        }

        Claim claim = new Claim(grid);
        new ClaimController(claim);
    }
}
