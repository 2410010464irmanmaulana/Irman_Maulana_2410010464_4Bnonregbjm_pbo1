# Proyek Akhir Pemrograman Berbasis Objek 1

Proyek ini adalah contoh sederhana aplikasi sistem dealer mobil menggunakan Java sebagai tugas akhir dari mata kuliah pemrograman berbasis objek 1.

## Deskripsi

Aplikasi ini digunakan untuk mengelola data mobil pada sebuah dealer,pengguna dapat melihat daftar mobil,mencari mobil,berdasarkan tahun,membeli mobil,serta keluar dari program.

Aplikasi ini mengimplementasikan beberapa konsep penting dalam pemrograman berorientasi objek (OOP) seperti Class, Object, Atribut, Method Constructor, Method Mutator, Method Accessor, Encapsulation, Inheritance, Overloading, Overriding, Seleksi, Perulangan, IO Sederhana, Array, dan Error Handling.

## Penjelasan Kode

Berikut adalah bagian kode yang relevan dengan konsep OOP yang dijelaskan:

1. **Class** adalah template atau blueprint dari object. Pada kode ini, `kendaraan`, `Mobil`, dan `Dealer dan ` , `main` adalah contoh dari class.

```bash
public class kendaraan {
    ...
}

public class Mobil extends Kendaraan {
    ...
}

public class Dealer {
    ...
}
public class main{
    ...
}
```

2. **Object** adalah instance dari class. adalah contoh pembuatan object.

```bash
Dealer dealer = new Dealer();

private Mobil[] daftarMobil = {
    new Mobil(2023, "Avanza", "Toyota", 250000000),
    new Mobil(2022, "Brio", "Honda", 200000000),
    new Mobil(2024, "Xpander", "Mitsubishi", 280000000),
    new Mobil(2023, "Ertiga", "Suzuki", 230000000),
    new Mobil(2022, "Sigra", "Daihatsu", 170000000)
};
```

3. **Atribut** adalah variabel yang ada dalam class.

```bash
int tahun;
private String nama;
private String merk;
private int harga;

private boolean tersedia;
```

4. **Constructor** adalah method yang pertama kali dijalankan pada saat pembuatan object.

```bash
public Kendaraan(int tahun, String nama, String merk, int harga) {
    this.tahun = tahun;
    this.nama = nama;
    this.merk = merk;
    this.harga = harga;
}

public Mobil(int tahun, String nama, String merk, int harga) {
    super(tahun, nama, merk, harga);
    this.tersedia = true;
}
```

5. **Mutator** atau setter digunakan untuk mengubah nilai dari suatu atribut.

```bash
public void setHarga(int harga) {
    this.harga = harga;
}

public void setTersedia(boolean tersedia) {
    this.tersedia = tersedia;
}
```

6. **Accessor** atau getter digunakan untuk mengambil nilai dari suatu atribut. Pada kode ini, `getNama`, `gettahun`, `getTahunMerk`, `getharga`, adalah contoh method accessor.

```bash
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

public boolean isTersedia() {
    return tersedia;
}
```

7. **Encapsulation** adalah konsep menyembunyikan data dengan membuat atribut menjadi private dan hanya bisa diakses melalui method. dienkapsulasi dan hanya bisa diakses melalui method getter dan setter.

```bash
private String nama;
private String merk;
private int harga;
private boolean tersedia;```

8. **Inheritance** adalah konsep di mana sebuah class bisa mewarisi property dan method dari class lain. Pada kode ini, `Mobil` mewarisi `Kendaraan` dengan sintaks `extends`.

```bash
public class Mobil extends Kendaraan {
    ...
}
```

9. **Polymorphism** adalah konsep di mana sebuah nama dapat digunakan untuk merujuk ke beberapa tipe atau bentuk objek berbeda. Ini memungkinkan metode-metode dengan nama yang sama untuk berperilaku berbeda tergantung pada tipe objek yang mereka manipulasi, polymorphism bisa berbentuk Overloading ataupun Overriding..

```bash
public void tampilkanInfo() {
    System.out.println("Tahun  : " + tahun);
    System.out.println("Nama   : " + nama);
    System.out.println("Merk   : " + merk);
    System.out.println("Harga  : Rp " + harga);
}

@Override
public void tampilkanInfo() {
    super.tampilkanInfo();
    System.out.println("Status : " + (tersedia ? "Tersedia" : "Terjual"));
    System.out.println("-----------------------------------");
}
```

10. **Seleksi** adalah statement kontrol yang digunakan untuk membuat keputusan berdasarkan kondisi. Pada kode ini, digunakan seleksi `if else` dan seleksi `switch` dalam method.

```bash
if (mobil == null) {

    System.out.println("Mobil tidak ditemukan.");

} else if (!mobil.isTersedia()) {

    System.out.println("Maaf, mobil sudah terjual.");

} else {

    mobil.setTersedia(false);

}

switch (pilihan) {

    case 1:
        dealer.tampilkanDaftarMobil();
        break;

    case 2:
        break;

    case 3:
        break;

    case 4:
        break;

    default:
        System.out.println("Pilihan tidak tersedia.");
}
```

11. **Perulangan** adalah statement kontrol yang digunakan untuk menjalankan blok kode berulang kali. Pada kode ini, digunakan loop `for` untuk meminta input dan menampilkan data.

```bash
for (Mobil mobil : daftarMobil) {
    mobil.tampilkanInfo();
}

do {

} while (pilihan != 4);

```

12. **Input Output Sederhana** digunakan untuk menerima input dari user dan menampilkan output ke user. Pada kode ini, digunakan class `Scanner` untuk menerima input dan method `System.out.println` untuk menampilkan output.

```bash
Scanner input = new Scanner(System.in);

System.out.print("Pilih Menu : ");
pilihan = input.nextInt();

```

13. **Array** adalah struktur data yang digunakan untuk menyimpan beberapa nilai dalam satu variabel. adalah contoh penggunaan array.

```bash
System.out.println("Dealer Mobil Maju Jaya");
private Mobil[] daftarMobil = {
    new Mobil(2023, "Avanza", "Toyota", 250000000),
    new Mobil(2022, "Brio", "Honda", 200000000),
    new Mobil(2024, "Xpander", "Mitsubishi", 280000000),
    new Mobil(2023, "Ertiga", "Suzuki", 230000000),
    new Mobil(2022, "Sigra", "Daihatsu", 170000000)
};

```

14. **Error Handling** digunakan untuk menangani error yang mungkin terjadi saat runtime. Pada kode ini, digunakan `try catch` untuk menangani error.

```bash
try {

    System.out.print("Pilih Menu : ");
    pilihan = input.nextInt();

} catch (Exception e) {

    System.out.println("Input harus berupa angka!");
    input.nextLine();

}
```

## Usulan nilai

| No  | Materi         |  Nilai  |
| :-: | -------------- | :-----: |
|  1  | Class          |    5    |
|  2  | Object         |    5    |
|  3  | Atribut        |    5    |
|  4  | Constructor    |    5    |
|  5  | Mutator        |    5    |
|  6  | Accessor       |    5    |
|  7  | Encapsulation  |    5    |
|  8  | Inheritance    |    5    |
|  9  | Polymorphism   |   10    |
| 10  | Seleksi        |    5    |
| 11  | Perulangan     |    5    |
| 12  | IO Sederhana   |   10    |
| 13  | Array          |   15    |
| 14  | Error Handling |   15    |
|     | **TOTAL**      | **100** |

## Pembuat

Nama  : Irman Maulana
NPM   : 2410010464
kelas : 4b_nonregbjm
