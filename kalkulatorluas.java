public class kalkulatorluas {
    static int hitungpersegipanjang(int panjang, int lebar) {
        return panjang * lebar;
}

   public static void main(String[] args) {
        int panjang = 10;
        int lebar = 5;
        int luas = hitungpersegipanjang(panjang, lebar);
        System.out.println("Luas persegi panjang: " + luas);
        System.out.println("lebar : " + lebar);
        System.out.println("luas persegi panjang = " + luas);
    }
}