/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ACER
 */
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        //io sederhana (scanner)untuk menerima input dari pengguna
        //membuat objek scanner untuk input keyboard
        Scanner input = new Scanner(System.in);
        Dealer dealer = new Dealer();
        
        //atribute (variabel)
        int pilihan = 0;
        int tahun;
        
        //perulangan (do-while)
        //menu akan terus tampil sampai pengguna memilih menu 4
        do {

            System.out.println("\n==================================");
            System.out.println("      DEALER MOBIL MAJU JAYA");
            System.out.println("==================================");
            System.out.println("1. Lihat Daftar Mobil");
            System.out.println("2. Cari Mobil");
            System.out.println("3. Beli Mobil");
            System.out.println("4. Keluar");
            System.out.println("==================================");
            
            //error handling (try)
            //menangani kesalahan jika input bukan angka
            try {

                System.out.print("Pilih Menu : ");
                pilihan = input.nextInt();
                input.nextLine();
                
                //selection (switch-case)
                //memilih menu sesuai input pengguna
                switch (pilihan) {

                    case 1:
                        //menampilkan seluruh daftar mobil
                        dealer.tampilkanDaftarMobil();
                        break;

                    case 2:
                        System.out.print("Masukkan Tahun Mobil : ");
                        tahun = input.nextInt();
                        input.nextLine();

                        Mobil mobil = dealer.cariMobil(tahun);
                        //selection (if-else)
                        if (mobil != null) {
                            //menampilkan method tampilkaninfo()
                            mobil.tampilkanInfo();
                        } else {
                            System.out.println("Mobil tidak ditemukan.");
                        }
                        break;

                    case 3:
                        System.out.print("Masukkan Tahun Mobil yang ingin dibeli : ");
                        tahun = input.nextInt();

                        dealer.beliMobil(tahun);
                        break;

                    case 4:
                        System.out.println("Terima kasih telah menggunakan program Dealer Mobil.");
                        break;

                    default:
                        System.out.println("Pilihan tidak tersedia.");
                }

            } catch (Exception e) {
                //pesan jika input bukan angka
                System.out.println("Input harus berupa angka!");

                input.nextLine();

            }

        } while (pilihan != 4);

        input.close();

    }
}
