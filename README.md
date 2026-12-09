# Analisis dan Perbandingan Algoritma FPB (Euclid) Versi Iteratif dan Rekursif

Laporan Tugas Analisis Algoritma

## 1. Judul

**Analisis dan Perbandingan Kompleksitas Waktu Algoritma Faktor Persekutuan Terbesar (FPB) Euclid Versi Iteratif dan Rekursif.**

## 2. Anggota Kelompok

| No | NIM | Nama | Kontribusi |
|---|---|---|---|
| 1 | 108082500021 | Baptista Febrian Devano | Program benchmark, tabel dan grafik running time, analisis perbandingan teori vs percobaan, penyusunan laporan |
| 2 | 108082500001 | Mochamad Revaldo Brilliansyah | Implementasi versi rekursif, analisis T(n) rekursif, screenshot program |
| 3 | 108082500013 | I Putu Ade Rangga Putra | Implementasi versi iteratif, analisis T(n) iteratif, penulisan cara menjalankan program |

*Catatan: pembagian kontribusi di atas bersifat usulan; sesuaikan dengan pembagian kerja kelompok yang sebenarnya.*

## 3. Deskripsi Studi Kasus

Studi kasus yang dipilih adalah pencarian **Faktor Persekutuan Terbesar (FPB)** dari dua bilangan bulat positif a dan b, yaitu bilangan bulat terbesar yang membagi habis keduanya. Contoh: FPB(252, 105) = 21.

Masalah ini dipilih karena dapat diselesaikan dengan algoritma Euclid, yang punya dua bentuk implementasi alami (iteratif dan rekursif) dengan logika yang sama. Hal ini memungkinkan perbandingan yang adil antara kedua pendekatan dari sisi kompleksitas waktu, kompleksitas memori, dan running time sebenarnya.

Ukuran input didefinisikan sebagai **n = nilai b**. Operasi dasar yang dihitung adalah operasi modulo (`a % b`).

## 4. Deskripsi Dua Algoritma

Kedua algoritma bertumpu pada sifat: **FPB(a, b) = FPB(b, a mod b)**, dan **FPB(a, 0) = a**.

### 4.1 Versi Iteratif

Menggunakan perulangan `while`. Selama b ≠ 0, hitung sisa r = a mod b, lalu geser nilai (a ← b, b ← r). Saat b = 0, a adalah FPB.

```java
public static int fpbIteratif(int a, int b) {
    while (b != 0) {
        int r = a % b;
        a = b;
        b = r;
    }
    return a;
}
```

Tiap iterasi berbiaya konstan (satu modulo, dua penugasan, satu pengujian). Memori tambahan hanya variabel `r`, sehingga O(1).

### 4.2 Versi Rekursif

Memanggil dirinya sendiri dengan argumen (b, a mod b). Base case-nya adalah b = 0, yang mengembalikan a.

```java
public static int fpbRekursif(int a, int b) {
    if (b == 0) {
        return a;
    } else {
        return fpbRekursif(b, a % b);
    }
}
```

Relasi rekurens: **T(n) = T(a mod b) + c**, dengan T(0) = c₀. Setiap pemanggilan menambah satu frame pada call stack, sehingga memori O(log n).

## 5. Cara Menjalankan Program

Prasyarat: Java JDK 11 atau lebih baru (disarankan JDK 21).

**Versi iteratif**

```
java algoritmaFpbIteratif.java
```

**Versi rekursif**

```
java algoritmaFpbRekursif.java
```

**Program benchmark** (menghasilkan data CSV untuk tabel dan grafik)

```
java Benchmark.java > bench.csv
```

Alternatif dengan kompilasi manual: `javac NamaFile.java` kemudian `java NamaClass`. Benchmark mengukur waktu rata-rata 2.000.000 panggilan per titik data setelah pemanasan (warm-up) JIT.

## 6. Screenshot Program

![Screenshot keluaran program iteratif](Screenshotkeluaranprogramiteratif.png)
![Screenshot keluaran program rekursif](Screenshotkeluaranprogramrekursif.png)

*Gambar 1. Keluaran program iteratif dan rekursif untuk FPB(252, 105).*

Kedua versi menghasilkan nilai yang sama, yaitu **21**.

## 7. Tabel dan Grafik Running Time

Pengujian worst case memakai pasangan bilangan Fibonacci berurutan (a, b) = (F(k+1), F(k)), karena menghasilkan jumlah langkah terbanyak untuk ukuran input tertentu.

**Tabel 1. Hasil pengukuran worst case**

| k | a = F(k+1) | b = F(k) = n | Langkah iteratif | Langkah rekursif | Waktu iteratif (ns) | Waktu rekursif (ns) |
|---|---|---|---|---|---|---|
| 5 | 8 | 5 | 4 | 4 | 8.3 | 8.4 |
| 11 | 144 | 89 | 10 | 10 | 16.9 | 16.6 |
| 17 | 2.584 | 1.597 | 16 | 16 | 28.8 | 28.7 |
| 23 | 46.368 | 28.657 | 22 | 22 | 55.4 | 45.9 |
| 29 | 832.040 | 514.229 | 28 | 28 | 112.1 | 62.9 |
| 35 | 14.930.352 | 9.227.465 | 34 | 34 | 134.3 | 89.9 |
| 41 | 267.914.296 | 165.580.141 | 40 | 40 | 154.7 | 108.3 |
| 45 | 1.836.311.903 | 1.134.903.170 | 44 | 44 | 169.1 | 123.5 |

*Waktu adalah rata-rata per panggilan. Data lengkap ada pada file `bench.csv`.*

![Grafik running time worst case dan jumlah langkah](grafik_running_time.png)

*Gambar 2. Kiri: running time worst case (ns) terhadap n. Kanan: jumlah langkah terhadap n, dibandingkan kurva teoritis log_φ(n).*

## 8. Tabel Kelas Kompleksitas

| Versi | Kasus | Kondisi input | T(n) | Big-O / Notasi |
|---|---|---|---|---|
| Iteratif | Best case | b = 0, atau b membagi a (1 iterasi) | T(n) = c₁ | Θ(1) |
| Iteratif | Worst case | a, b Fibonacci berurutan | T(n) = c·log_φ(n) + c₂ | Θ(log n), O(log n) |
| Rekursif | Best case | b = 0 (langsung base case) | T(n) = c₀ | Θ(1) |
| Rekursif | Worst case | a, b Fibonacci berurutan | T(n) = T(n/φ) + c = c·log_φ(n) + c₀ | Θ(log n), O(log n) |

**Kompleksitas memori:** iteratif O(1), rekursif O(log n) karena kedalaman call stack.

**Dasar analisis worst case.** Pada pasangan Fibonacci, urutan sisanya adalah F(k−1), F(k−2), dan seterusnya, sehingga ada k iterasi. Karena F(k) ≈ φᵏ/√5 dengan φ ≈ 1,618, maka k ≈ log_φ(n). Teorema Lamé juga menyatakan bahwa jumlah langkah tidak melebihi 5 kali jumlah digit desimal b.

## 9. Analisis Perbandingan Teori vs Hasil Percobaan

**Jumlah langkah.** Teori memprediksi pertumbuhan logaritmik, Θ(log n). Hasil percobaan sesuai: ketika n naik dari 5 menjadi sekitar 1,1 miliar, jumlah langkah hanya naik dari 4 menjadi 44, dan titik data berimpit dengan kurva teoritis log_φ(n) pada grafik. Jumlah langkah versi iteratif dan rekursif identik pada semua titik uji, sesuai teori bahwa keduanya melakukan urutan operasi modulo yang sama.

**Running time.** Waktu nyata juga naik pelan terhadap n pada skala logaritmik, konsisten dengan Θ(log n). Namun ada dua catatan:

- Pada n di atas sekitar 10⁴, versi iteratif terukur lebih lambat daripada rekursif (misalnya 112,1 ns vs 62,9 ns pada k = 29). Secara teori keduanya sama. Selisih ini kemungkinan berasal dari optimisasi JIT (just-in-time compiler) Java dan noise pengukuran, bukan dari perbedaan algoritmik. Karena itu jumlah langkah lebih tepat dipakai sebagai bukti kompleksitas daripada waktu dinding.
- Pada n kecil, kurva waktu tidak mulus karena overhead pengukuran dan konstanta yang dominan.

**Best case.** Secara teori Θ(1) untuk kedua versi. Pengukuran waktu best case tidak disajikan karena kompiler JIT mengeliminasi perhitungan yang inputnya konstan, sehingga hasilnya menyesatkan. Best case cukup dibuktikan lewat analisis: satu iterasi atau satu panggilan saja.

**Memori.** Versi rekursif memakai stack sedalam O(log n). Untuk input 32-bit kedalaman maksimum sekitar 44 frame, jadi tidak menimbulkan risiko stack overflow. Versi iteratif tetap O(1).

**Kesimpulan.** Hasil percobaan mendukung analisis teori: kedua versi berkompleksitas waktu Θ(log n) pada worst case dan Θ(1) pada best case. Perbedaan praktisnya hanya pada penggunaan memori, di mana versi iteratif lebih hemat.

## 10. Referensi

1. Cormen, T. H., Leiserson, C. E., Rivest, R. L., & Stein, C. *Introduction to Algorithms*, 4th ed. MIT Press, 2022. (Bab 31: Number-Theoretic Algorithms, algoritma Euclid dan teorema Lamé.)
2. Levitin, A. *Introduction to the Design and Analysis of Algorithms*, 3rd ed. Pearson, 2012.
3. Knuth, D. E. *The Art of Computer Programming, Vol. 2: Seminumerical Algorithms*, 3rd ed. Addison-Wesley, 1997.
4. Oracle. *Java SE Documentation*. https://docs.oracle.com/en/java/
