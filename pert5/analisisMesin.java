public class analisisMesin {
    public static void main(String[] args) {
        defaultMesin[] mesin = new defaultMesin[5];

        mesin[0] = new mesinMotor("Honda Supra X", 125, "Bebek");
        mesin[1] = new mesinTraktor("Kubota MX5200", 520, 5.0);
        mesin[2] = new mesinTraktorListrik("EcoTrac Z900", 300, 4.2, 70);
        mesin[3] = new mesinMotor("Yamaha R25", 250, "Sport");
        mesin[4] = new mesinTraktorListrik("Volta FarmX", 200, 3.5, 80);

        System.out.println("=== DATA MESIN MEGATECH ===");
        for (defaultMesin m : mesin) {
            m.tampilInfo();
        }

        System.out.println("=== SUARA MESIN ===");
        for (defaultMesin m : mesin) {
            if (m instanceof mesinTraktorListrik) {
                ((mesinTraktorListrik) m).suaraMesin();
            } else if (m instanceof mesinMotor) {
                ((mesinMotor) m).suaraMesin();
            } else if (m instanceof mesinTraktor) {
                ((mesinTraktor) m).suaraMesin();
            }
        }

        System.out.println();

        defaultMesin top = mesin[0];
        for (defaultMesin m : mesin) {
            if (m.nilaiPerforma() > top.nilaiPerforma()) {
                top = m;
            }
        }
        System.out.println("=== MESIN PERFORMA TERTINGGI ===");
        System.out.println(top.namaMesin + " \u2192 " + top.nilaiPerforma());
        System.out.println();

        for (int i = 0; i < mesin.length - 1; i++) {
            for (int j = 0; j < mesin.length - i - 1; j++) {
                if (mesin[j].nilaiPerforma() < mesin[j + 1].nilaiPerforma()) {
                    defaultMesin temp = mesin[j];
                    mesin[j] = mesin[j + 1];
                    mesin[j + 1] = temp;
                }
            }
        }

        System.out.println("=== TOP 3 MESIN TERBAIK ===");
        for (int i = 0; i < 3; i++) {
            System.out.println((i + 1) + ". " + mesin[i].namaMesin + " \u2192 " + mesin[i].nilaiPerforma());
        }
    }
}