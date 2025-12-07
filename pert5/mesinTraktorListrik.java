public class mesinTraktorListrik extends mesinTraktor {
    double kapasitasBaterai;

    public mesinTraktorListrik(String namaMesin, int tenagaHP, double kapasitasTarik, double kapasitasBaterai) {
        super(namaMesin, tenagaHP, kapasitasTarik);
        this.kapasitasBaterai = kapasitasBaterai;
    }

    @Override
    public void tampilInfo() {
        System.out.println("Mesin Traktor Listrik " + namaMesin + " | Tarik: " + kapasitasTarik + " ton | Baterai: " + kapasitasBaterai + " kWh | Tenaga: " + tenagaHP + " HP");
        System.out.println("Kategori: " + kategoriMesin());
        System.out.println("Performa: " + nilaiPerforma());
        System.out.println();
    }

    @Override
    public double nilaiPerforma() {
        return (tenagaHP * 1.1) + (kapasitasBaterai * 5);
    }

    @Override
    public String kategoriMesin() {
        return "Mesin Traktor Listrik";
    }

    @Override
    public void suaraMesin() {
        System.out.println("Bzzzzz! Mesin traktor listrik aktif!");
    }
}