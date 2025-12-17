/**
 * Minimaler Starter zum Demonstrieren der Darstellung. Erzeugt einen kleinen
 * Claim mit Beispiel-Schichten.
 */
public class Main {
    public static void main(String[] args) {
        // Beispiel-Claim 3x6
        Parzelle[][] grid = new Parzelle[3][6];

        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 6; c++) {
                Stack<Erdschicht> st = new Stack<>();
                // oberste Schicht variiert: Werte zwischen 5 und 30
                double top = 5.0 + r * 6.0; // 5, 11, 17
                double mid = 10.0 + c * 4.0; // 10,14,18,22,26,30
                double bottom = 20.0; // constant
                st.push(new Erdschicht((c % 2 == 0) ? "Sand" : "Humus", top, 0.01));
                st.push(new Erdschicht("Lehm", mid, 0.005));
                st.push(new Erdschicht("Ton", bottom, 0.002));
                grid[r][c] = new Parzelle(st);
            }
        }

        Claim claim = new Claim(grid);
        new ClaimController(claim);
    }
}
