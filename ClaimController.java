/**
 * Einfacher Controller, der ein `Claim` und die zugehörige `ClaimView`
 * verbindet. Kapselt zukünftige Logik (z. B. Abbauen per UI).
 */
public class ClaimController {

    private Claim claim;
    private ClaimView view;

    public ClaimController(Claim pClaim) {
        this.claim = pClaim;
        this.view = new ClaimView(pClaim, 48);
    }

    public Claim getClaim() {
        return claim;
    }

    public ClaimView getView() {
        return view;
    }

}
