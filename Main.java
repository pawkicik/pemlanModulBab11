import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class Main {
    public static void main(String[] args) {

        ArrayList<Pemain> timA = new ArrayList<>();
        ArrayList<Pemain> timB = new ArrayList<>();

        int[][] rawTimA = {
            {168, 50}, {170, 60}, {165, 56}, {168, 55}, {172, 60},
            {170, 70}, {169, 66}, {165, 56}, {171, 72}, {166, 56}
        };

        int[][] rawTimB = {
            {170, 66}, {167, 60}, {165, 59}, {166, 58}, {168, 58},
            {175, 71}, {172, 68}, {171, 68}, {168, 65}, {169, 60}
        };

        for (int i = 0; i < 10; i++) {
            timA.add(new Pemain("A", i + 1, rawTimA[i][0], rawTimA[i][1]));
            timB.add(new Pemain("B", i + 1, rawTimB[i][0], rawTimB[i][1]));
        }


        System.out.println("==================================================");
        System.out.println("          BAGIAN 1: PENGURUTAN & STATISTIK        ");
        System.out.println("==================================================");

 
        ArrayList<Pemain> semuaPemain = new ArrayList<>();
        semuaPemain.addAll(timA);
        semuaPemain.addAll(timB);

   
        System.out.println("\n1a. Pengurutan Berdasarkan Tinggi Badan (Ascending):");
        Collections.sort(semuaPemain, Comparator.comparingInt(Pemain::getTinggiBadan));
        cetakDaftar(semuaPemain);

        System.out.println("\n1a. Pengurutan Berdasarkan Tinggi Badan (Descending):");
        Collections.sort(semuaPemain, Comparator.comparingInt(Pemain::getTinggiBadan).reversed());
        cetakDaftar(semuaPemain);

 
        System.out.println("\n1b. Pengurutan Berdasarkan Berat Badan (Ascending):");
        Collections.sort(semuaPemain, Comparator.comparingInt(Pemain::getBeratBadan));
        cetakDaftar(semuaPemain);

        System.out.println("\n1b. Pengurutan Berdasarkan Berat Badan (Descending):");
        Collections.sort(semuaPemain, Comparator.comparingInt(Pemain::getBeratBadan).reversed());
        cetakDaftar(semuaPemain);

    
        System.out.println("\n1c. Nilai Maksimum dan Minimum per Tim:");
        cariDanCetakMinMax(timA, "A");
        cariDanCetakMinMax(timB, "B");

        ArrayList<Pemain> timC = new ArrayList<>(timB);
        System.out.println("\n1d. Berhasil menyalin Tim B ke Tim C. Jumlah anggota Tim C: " + timC.size());


        System.out.println("\n==================================================");
        System.out.println("          BAGIAN 2: BINARY SEARCH LOGIC           ");
        System.out.println("==================================================");

    
        Collections.sort(timB, Comparator.comparingInt(Pemain::getTinggiBadan));
        int totalTinggi168 = hitungFrekuensiBinarySearch(timB, 168, true);
        int totalTinggi160 = hitungFrekuensiBinarySearch(timB, 160, true);
        System.out.println("2b. Jumlah pemain Tim B dengan tinggi 168 cm: " + totalTinggi168);
        System.out.println("    Jumlah pemain Tim B dengan tinggi 160 cm: " + totalTinggi160);

        Collections.sort(timA, Comparator.comparingInt(Pemain::getBeratBadan));
        int totalBerat56 = hitungFrekuensiBinarySearch(timA, 56, false);
        int totalBerat53 = hitungFrekuensiBinarySearch(timA, 53, false);
        System.out.println("\n2c. Jumlah pemain Tim A dengan berat 56 kg: " + totalBerat56);
        System.out.println("    Jumlah pemain Tim A dengan berat 53 kg: " + totalBerat53);

    
        System.out.println("\n2d. Validasi Kesamaan Atribut Antara Anggota Tim A dan Tim B:");
        cekKesamaanAtributTim(timA, timB);
    }


    private static void cetakDaftar(ArrayList<Pemain> daftar) {
        for (Pemain p : daftar) {
            System.out.println("   " + p);
        }
    }


    private static void cariDanCetakMinMax(ArrayList<Pemain> tim, String namaTim) {
        Pemain maxTinggi = Collections.max(tim, Comparator.comparingInt(Pemain::getTinggiBadan));
        Pemain minTinggi = Collections.min(tim, Comparator.comparingInt(Pemain::getTinggiBadan));
        Pemain maxBerat = Collections.max(tim, Comparator.comparingInt(Pemain::getBeratBadan));
        Pemain minBerat = Collections.min(tim, Comparator.comparingInt(Pemain::getBeratBadan));

        System.out.println("   [Tim " + namaTim + "] Tinggi Max: " + maxTinggi.getTinggiBadan() + " cm, Min: " + minTinggi.getTinggiBadan() + " cm");
        System.out.println("   [Tim " + namaTim + "] Berat Max: " + maxBerat.getBeratBadan() + " kg, Min: " + minBerat.getBeratBadan() + " kg");
    }

    private static int hitungFrekuensiBinarySearch(ArrayList<Pemain> list, int target, boolean isTinggi) {
        int low = 0;
        int high = list.size() - 1;
        int indeksDitemukan = -1;


        while (low <= high) {
            int mid = low + (high - low) / 2;
            int nilaiSeka= isTinggi ? list.get(mid).getTinggiBadan() : list.get(mid).getBeratBadan();

            if (nilaiSeka == target) {
                indeksDitemukan = mid;
                break;
            } else if (nilaiSeka < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }


        if (indeksDitemukan == -1) {
            return 0;
        }

 
        int count = 1;
        

        int kiri = indeksDitemukan - 1;
        while (kiri >= 0) {
            int nilaiKiri = isTinggi ? list.get(kiri).getTinggiBadan() : list.get(kiri).getBeratBadan();
            if (nilaiKiri == target) {
                count++;
                kiri--;
            } else {
                break;
            }
        }


        int kanan = indeksDitemukan + 1;
        while (kanan < list.size()) {
            int nilaiKanan = isTinggi ? list.get(kanan).getTinggiBadan() : list.get(kanan).getBeratBadan();
            if (nilaiKanan == target) {
                count++;
                kanan++;
            } else {
                break;
            }
        }

        return count;
    }

  
    private static void cekKesamaanAtributTim(ArrayList<Pemain> timA, ArrayList<Pemain> timB) {
       
        Collections.sort(timB, Comparator.comparingInt(Pemain::getTinggiBadan));
        boolean adaSamaTinggi = false;
        
        for (Pemain pA : timA) {
            int hasilSearch = binarySearchAtribut(timB, pA.getTinggiBadan(), true);
            if (hasilSearch != -1) {
                System.out.println("   -> Ditemukan kesamaan tinggi badan: " + pA.getTinggiBadan() + " cm (Tim A No " + pA.getNo() + " sama dengan Tim B No " + timB.get(hasilSearch).getNo() + ")");
                adaSamaTinggi = true;
            }
        }


        Collections.sort(timB, Comparator.comparingInt(Pemain::getBeratBadan));
        boolean adaSamaBerat = false;

        for (Pemain pA : timA) {
            int hasilSearch = binarySearchAtribut(timB, pA.getBeratBadan(), false);
            if (hasilSearch != -1) {
                System.out.println("   -> Ditemukan kesamaan berat badan: " + pA.getBeratBadan() + " kg (Tim A No " + pA.getNo() + " sama dengan Tim B No " + timB.get(hasilSearch).getNo() + ")");
                adaSamaBerat = true;
            }
        }

        if (!adaSamaTinggi && !adaSamaBerat) {
            System.out.println("   -> Tidak ada pemain di Tim A yang memiliki tinggi atau berat badan yang sama dengan pemain di Tim B.");
        }
    }

 
    private static int binarySearchAtribut(ArrayList<Pemain> list, int target, boolean isTinggi) {
        int low = 0;
        int high = list.size() - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            int nilai = isTinggi ? list.get(mid).getTinggiBadan() : list.get(mid).getBeratBadan();
            if (nilai == target) return mid;
            if (nilai < target) low = mid + 1;
            else high = mid - 1;
        }
        return -1;
    }
}