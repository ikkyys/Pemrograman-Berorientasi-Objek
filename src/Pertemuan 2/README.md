
# Pemrograman Berorientasi Objek

Repository ini berisi tugas dan latihan mata kuliah **Pemrograman Berorientasi Objek (PBO)** menggunakan bahasa pemrograman **Java**. Pengerjaan dilakukan secara bertahap mengikuti materi dan modul yang diberikan pada setiap pertemuan.

## Identitas

- **Nama:** Muhamad Rizky Khairussalam
- **Mata Kuliah:** Pemrograman Berorientasi Objek
- **Bahasa Pemrograman:** Java

---

## Week 2 - Data Type, Variable, Method, and Expression

Pada pertemuan kedua, materi yang dipelajari meliputi:

- Data Type
- Variable
- Method
- Statement and Expression
- Operator
- Input and Output
- Math Method

### Quiz: Menghitung Volume Tabung

Pada quiz Week 2, dibuat program sederhana untuk menghitung volume tabung berdasarkan jari-jari dan tinggi yang dimasukkan oleh pengguna.

**Rumus Volume Tabung:**

V = π × r² × t

Keterangan:
- V = Volume tabung
- r = Jari-jari tabung
- t = Tinggi tabung
- π = Konstanta pi

### Source Code

```java
import java.util.Scanner;

public class QuizWeek2 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        double r, t, volume;

        System.out.print("Masukkan jari-jari tabung: ");
        r = input.nextDouble();

        System.out.print("Masukkan tinggi tabung: ");
        t = input.nextDouble();

        volume = Math.PI * Math.pow(r, 2) * t;

        System.out.println("Volume tabung = " + volume);

        input.close();
    }
}
```

### Contoh Input dan Output

```text
Masukkan jari-jari tabung: 6
Masukkan tinggi tabung: 10
Volume tabung = 1130.9733552923256
```

### Penjelasan Program

Program ini digunakan untuk menghitung volume tabung berdasarkan jari-jari dan tinggi yang dimasukkan oleh pengguna.

Program menggunakan `Scanner` untuk menerima input. Variabel `r`, `t`, dan `volume` menggunakan tipe data `double` agar dapat menyimpan angka desimal.

Perhitungan volume menggunakan rumus π × r² × t. `Math.PI` digunakan untuk mendapatkan nilai pi, sedangkan `Math.pow()` digunakan untuk menghitung jari-jari pangkat dua.

Hasil perhitungan kemudian ditampilkan menggunakan `System.out.println()`.

### Materi yang Diterapkan

| Materi | Penerapan |
|---|---|
| Data Type | `double` |
| Variable | `r`, `t`, `volume` |
| Method | `main()` |
| Input | `Scanner` |
| Expression | Rumus volume tabung |
| Math Method | `Math.PI`, `Math.pow()` |
| Output | `System.out.println()` |

---

## Struktur Repository

```text
Pemrograman-Berorientasi-Objek/
│
├── Quiz/
│   └── QuizWeek2.java
│
├── docs/
│   └── Laporan Week 2
│
├── src/
│
└── README.md
```

## Cara Menjalankan Program

Pastikan Java Development Kit (JDK) sudah terpasang.

Buka terminal pada folder tempat file `QuizWeek2.java` disimpan, kemudian jalankan:

```bash
javac QuizWeek2.java
java QuizWeek2
```

---

**Repository ini digunakan sebagai dokumentasi proses pembelajaran dan pengerjaan tugas mata kuliah Pemrograman Berorientasi Objek.**