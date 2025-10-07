import java.util.ArrayList;
import java.util.List;

public class ShpenzimeManager {
    private List<Shpenzime> shpenzimet = new ArrayList<>();

    // Shto një regjistrim të ri
    public void addShpenzime(Shpenzime s) {
        shpenzimet.add(s);
    }

    // Merr listën e regjistrimeve (për gjenerimin e ID-ve)
    public List<Shpenzime> getShpenzimet() {
        return shpenzimet;
    }

    // Kalkulo totalin e të ardhurave
    public double getTotalArdhura() {
        double total = 0;
        for (Shpenzime s : shpenzimet) {
            total += s.getVlereArdhura();
        }
        return total;
    }

    // Kalkulo totalin e shpenzimeve
    public double getTotalShpenzime() {
        double total = 0;
        for (Shpenzime s : shpenzimet) {
            total += s.getVlereShpenzime();
        }
        return total;
    }

    // Llogarit diferencën midis të ardhurave dhe shpenzimeve
    public double getDiferenca() {
        return getTotalArdhura() - getTotalShpenzime();
    }

    // Fshi të gjitha regjistrimet
    public void clear() {
        shpenzimet.clear();
    }
}
