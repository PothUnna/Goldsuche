/*
* Eine Datenklasse, die eine Erdschicht beschreibt. Sie enthält Infomationen über Sorte, dicke und Goldanteil. 
Attribute: sorte, dicke, goldanteil
Konstruktor: Erdschicht(sorte: String, dicke: double, goldanteil: double)
Methoden:
+ gibSorte(): String
+ gibDicke(): double
+ gibGoldanteil(): double
+ wwascheAus(): double
+ trageAb(pDicke: double): Erdschicht
 */
public class Erdschicht {
    private String sorte;
    private double dicke;
    private double goldanteil;

    public Erdschicht(String sorte, double dicke, double goldanteil) {
        this.sorte = sorte;
        this.dicke = dicke;
        this.goldanteil = goldanteil;
    }

    public String gibSorte() {
        return sorte;
    }

    public double gibDicke() {
        return dicke;
    }

    public double gibGoldanteil() {
        return goldanteil;
    }

    public double wwascheAus() {
        return dicke * goldanteil;
    }

    public Erdschicht trageAb(double pDicke) {
        if (pDicke >= dicke) {
            return new Erdschicht(sorte, 0, goldanteil);
        } else {
            return new Erdschicht(sorte, dicke - pDicke, goldanteil);
        }
    }

    public String toString() {
        return "Erdschicht [sorte=" + sorte + ", dicke=" + dicke + ", goldanteil=" + goldanteil + "]";
    }
}