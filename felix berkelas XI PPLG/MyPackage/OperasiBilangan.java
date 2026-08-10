package MyPackage;

public class OperasiBilangan {
    public int bilpertama;
    public int bilkedua;

    public void hitungpenjumlahan() {
        int hasil = bilpertama + bilkedua;
        System.out.println("Hasil penjumlahan: " + hasil);
    }

    public void hitungpengurangan() {
        int hasil = bilpertama - bilkedua;
        System.out.println("Hasil pengurangan: " + hasil);
    }
}