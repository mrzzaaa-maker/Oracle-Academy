public class StudentGPA {
    private String nama;
    private int kredit;
    private double ip;
    private double poinMutu;

    public StudentGPA(String nama, int kredit, double poinMutu) {
        this.nama = nama;
        this.kredit = kredit;
        this.poinMutu = poinMutu;
        this.ip = hitungIP();
    }

    public double hitungIP() {
        if (kredit == 0) return 0.0;
        return poinMutu / kredit;
    }

    public void tambahKelas(int kreditBaru, double poinMutuBaru) {
        this.kredit += kreditBaru;
        this.poinMutu += poinMutuBaru;
        this.ip = hitungIP();
    }

    public String getNama() { return nama; }
    public int getKredit() { return kredit; }
    public double getPoinMutu() { return poinMutu; }
    public double getIP() { return ip; }
}
