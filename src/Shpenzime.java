import java.time.LocalDate;

public class Shpenzime {
    private int id;
    private double vlereArdhura;
    private double vlereShpenzime;
    private LocalDate data;
    private int sasi;
    private String lloji; // për specifikimin e llojit të shpenzimit

    public Shpenzime(int id, double vlereArdhura, double vlereShpenzime, LocalDate data, int sasi, String lloji) {
        this.id = id;
        this.vlereArdhura = vlereArdhura;
        this.vlereShpenzime = vlereShpenzime;
        this.data = data;
        this.sasi = sasi;
        this.lloji = lloji;
    }

    // Getters dhe Setters

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public double getVlereArdhura() { return vlereArdhura; }
    public void setVlereArdhura(double vlereArdhura) { this.vlereArdhura = vlereArdhura; }

    public double getVlereShpenzime() { return vlereShpenzime; }
    public void setVlereShpenzime(double vlereShpenzime) { this.vlereShpenzime = vlereShpenzime; }

    public LocalDate getData() { return data; }
    public void setData(LocalDate data) { this.data = data; }

    public int getSasi() { return sasi; }
    public void setSasi(int sasi) { this.sasi = sasi; }

    public String getLloji() { return lloji; }
    public void setLloji(String lloji) { this.lloji = lloji; }
}
