/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ACER
 */
public class Kendaraan {

    // Atribut (Encapsulation)
    //menyimpan data kendaraan
    //atribut dibuat private agar hanya bisa diakses menggunakan setter dan getter saja
    private int tahun;
    private String nama;
    private String merk;
    private int harga;

    // Constructor
    //digunakan untuk memberikan nilai awal saat objek dibuat
    public Kendaraan(int tahun, String nama, String merk, int harga) {
        this.tahun = tahun;
        this.nama = nama;
        this.merk = merk;
        this.harga = harga;
    }

    // Accessor (Getter)
    //digunakan untuk mengambil nilai atribute private
    public int getTahun() {
        return tahun;
    }

    public String getNama() {
        return nama;
    }

    public String getMerk() {
        return merk;
    }

    public int getHarga() {
        return harga;
    }

    // Mutator (Setter)
    //digunakan untuk mengubah nilai atribut
    public void setHarga(int harga) {
        this.harga = harga;
    }

    // Method yang nanti akan dioverride (Polymorphism)
    //method ini akan di override oleh class mobil
    public void tampilkanInfo() {
        System.out.println("Tahun  : " + tahun);
        System.out.println("Nama  : " + nama);
        System.out.println("Merk  : " + merk);
        System.out.println("Harga : Rp " + harga);
    }
}