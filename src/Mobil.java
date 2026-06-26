/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ACER
 */
//inheritance (extends)
//untuk mewarisi class kendaraan yg pertma kita buat tadi
public class Mobil extends Kendaraan {

    // Atribut tambahan
    //encapsulation
    //atribut dibuat private agar tidak dapat diakses langsung
    private boolean tersedia;

    // Constructor
    //digunakan untuk memberikan nilai awal objek mobil
    public Mobil(int tahun, String nama, String merk, int harga) {
        super(tahun, nama, merk, harga);
        this.tersedia = true;
    }

    // Accessor (Getter)
    //digunakan untuk mengambil status mobil
    public boolean isTersedia() {
        return tersedia;
    }

    // Mutator (Setter)
    //digunakan untuk mengubah status mobil
    public void setTersedia(boolean tersedia) {
        this.tersedia = tersedia;
    }

    // Polymorphism (Method Overriding)
    //mengubah method tampilkaninfo() yang ada pada class kendaraan
    @Override
    public void tampilkanInfo() {
        //memanggil method tampilkaninfo()
        super.tampilkanInfo();
        System.out.println("Status : " + (tersedia ? "Tersedia" : "Terjual"));
        System.out.println("-----------------------------------");
    }
}