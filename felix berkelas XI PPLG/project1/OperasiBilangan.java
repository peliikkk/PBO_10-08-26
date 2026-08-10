package project1;

public class OperasiBilangan {
    public int bilpertama;
    public int bilkedua;

    public void hitungperkalian() {
        int hasil = bilpertama * bilkedua;
        System.out.println("Hasil perkalian: " + hasil);
    }

    public void hitungpembagian() {
        if (bilkedua != 0) {
            int hasil = bilpertama / bilkedua;
            System.out.println("Hasil pembagian: " + hasil);
        } else {
            System.out.println("Pembagian dengan nol tidak diperbolehkan.");
        }
    }
}