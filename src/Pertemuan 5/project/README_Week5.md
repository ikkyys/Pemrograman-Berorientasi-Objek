# Week 5 - Encapsulation

## Task Modul
Implementasikan encapsulation dalam program yang telah dibuat.

## Penerapan pada Sistem Reservasi Lapangan Badminton

Encapsulation diterapkan dengan menyembunyikan atribut class menggunakan access modifier `private`. Nilai atribut diakses atau diubah melalui method `getter` dan `setter` yang bersifat `public`.

### Class `Reservasi`
Atribut private:
- `nama`
- `tanggal`
- `lapangan`

Getter dan setter:
- `getNama()` dan `setNama()`
- `getTanggal()` dan `setTanggal()`
- `getLapangan()` dan `setLapangan()`

### Class `Booking`
Atribut private:
- `mulai`
- `selesai`
- `biaya`
- `aktif`

Nilai atribut diakses melalui getter dan diubah melalui setter.

### Class `ReservasiBadminton`
Konstanta harga per jam menggunakan `private static final int HARGA_PER_JAM`, sehingga tidak dapat diakses langsung dari luar class dan nilainya tidak dapat diubah.

## Cara Menjalankan

Buka terminal di dalam folder `Project`, lalu jalankan:

```bash
javac *.java
java ReservasiBadminton
```

## Catatan
Program tetap mempertahankan fitur reservasi dari versi sebelumnya. Perubahan Week 5 difokuskan pada penerapan dan penegasan encapsulation sesuai materi modul.
