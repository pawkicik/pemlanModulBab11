public class Pemain {
    private String tim;
    private int no;
    private int tinggiBadan;
    private int beratBadan;

    public Pemain(String tim, int no, int tinggiBadan, int beratBadan) {
        this.tim = tim;
        this.no = no;
        this.tinggiBadan = tinggiBadan;
        this.beratBadan = beratBadan;
    }

    public String getTim() {
        return tim;
    }

    public int getNo() {
        return no;
    }

    public int getTinggiBadan() {
        return tinggiBadan;
    }

    public int getBeratBadan() {
        return beratBadan;
    }

    @Override
    public String toString() {
        return String.format("Tim %s (No %2d) -> Tinggi: %d cm, Berat: %d kg", 
                tim, no, tinggiBadan, beratBadan);
    }
}