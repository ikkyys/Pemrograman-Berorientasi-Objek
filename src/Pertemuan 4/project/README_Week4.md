# Week 4 - Function and Parameter

Folder ini berisi pengembangan Sistem Reservasi Lapangan Badminton dengan menerapkan materi Function and Parameter dari modul Week 4.

## Penerapan Function

- `tampilLapangan()` merupakan function `void` untuk menampilkan daftar lapangan.
- `simpanBooking(...)` merupakan function `void` dengan parameter untuk menyimpan data reservasi.
- `prosesBooking(...)` merupakan function `void` dengan parameter untuk memproses input reservasi.
- `lihatBooking(...)` merupakan function `void` dengan parameter untuk menampilkan data booking.
- `batalBooking(...)` merupakan function `void` dengan parameter untuk membatalkan booking.
- `hitungBiaya(...)` merupakan function yang mengembalikan nilai `int` melalui `return`.
- `cekBentrok(...)` merupakan function yang mengembalikan nilai `boolean` melalui `return`.

## Parameter

Parameter digunakan untuk mengirimkan data yang dibutuhkan function. Contohnya:
- `hitungBiaya(int mulai, int selesai, int hargaPerJam)`
- `cekBentrok(Booking[] data, int lapangan, String tanggal, int mulai, int selesai)`
- `simpanBooking(Booking[] data, String nama, String tanggal, int lapangan, int mulai, int selesai, int biaya)`

## Menjalankan Program

Buka terminal pada folder `Project`, lalu jalankan:

```bash
javac *.java
java ReservasiBadminton
```

Program tetap menggunakan struktur class yang sudah ada pada project sebelumnya. Perubahan Week 4 berfokus pada penjelasan dan penerapan function, parameter, serta nilai kembali (`return`).
