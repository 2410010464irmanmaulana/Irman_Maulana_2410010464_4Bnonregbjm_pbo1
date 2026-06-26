/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ACER
 */
public class Dealer {

    // Array Object
    //menyimpan kumpulan objek mobil dalam sebuah array
    private Mobil[] daftarMobil = {
        new Mobil(2023, "Avanza", "Toyota", 250000000),
        new Mobil(2022, "Brio", "Honda", 200000000),
        new Mobil(2024, "Xpander", "Mitsubishi", 280000000),
        new Mobil(2023, "Ertiga", "Suzuki", 230000000),
        new Mobil(2022, "Sigra", "Daihatsu", 170000000)
    };

    // Menampilkan seluruh daftar mobil
    public void tampilkanDaftarMobil() {
        System.out.println("\n========== DAFTAR MOBIL ==========");
        
        //perulangan (for)
        for (Mobil mobil : daftarMobil) {
            mobil.tampilkanInfo();
        }
    }

    // Mencari mobil berdasarkan tahun
    public Mobil cariMobil(int tahun) {

        for (Mobil mobil : daftarMobil) {
            
            //selection (percabangan)
            if (mobil.getTahun()== tahun) {
                return mobil;
            }

        }

        return null;
    }

    // Membeli mobil
    public void beliMobil(int tahun) {

        Mobil mobil = cariMobil(tahun);
        //selection (if-else)
        if (mobil == null) {

            System.out.println("Mobil tidak ditemukan.");

        } else if (!mobil.isTersedia()) {

            System.out.println("Maaf, mobil sudah terjual.");

        } else {
            //muttator (setter) mrngubah status mobil menjadi terjual
            mobil.setTersedia(false);

            System.out.println("\n===== PEMBELIAN BERHASIL =====");
            //polymorphism method yang telah di override pada class mobil
            mobil.tampilkanInfo();
            System.out.println("Terima kasih telah membeli mobil.");

        }

    }

}
