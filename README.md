# Analisis dan Perbandingan Algoritma Linear Search dan Binary Search

Laporan Tugas Analisis Algoritma

## 1. Judul

**Analisis dan Perbandingan Kompleksitas Waktu Algoritma Linear Search (Iteratif) dan Binary Search (Rekursif) pada Pencarian Data Game.**

## 2. Anggota Kelompok

| No | NIM | Nama | Kontribusi |
|---|---|---|---|
| 1 | 108082500021 | Baptista Febrian Devano | Program benchmark, tabel dan grafik running time, analisis perbandingan teori vs percobaan, penyusunan laporan |
| 2 | 108082500001 | Mochamad Revaldo Brilliansyah | Implementasi Binary Search rekursif, analisis T(n) rekursif, screenshot program |
| 3 | 108082500013 | I Putu Ade Rangga Putra | Implementasi Linear Search iteratif, analisis T(n) iteratif, penulisan cara menjalankan program |

## 3. Deskripsi Studi Kasus

Studi kasus yang dipilih adalah **pencarian nama game** pada dataset penjualan video game (`vgsales.csv`, 16.598 data). Contoh: mencari "Wii Sports" (data pertama) dengan Linear Search cukup 1 perbandingan.

Masalah ini dipilih karena dapat diselesaikan dengan dua algoritma yang cara kerjanya berbeda, sehingga kompleksitas waktu, kompleksitas memori, dan running time keduanya dapat dibandingkan.

Ukuran input didefinisikan sebagai **n = jumlah data**. Operasi dasar yang dihitung adalah **perbandingan nama** (tidak membedakan huruf besar dan kecil).

## 4. Deskripsi Dua Algoritma

Kedua algoritma mencari nama pada daftar data game. Linear Search dapat bekerja pada data acak, sedangkan Binary Search mensyaratkan data yang sudah terurut.

### 4.1 Linear Search (Iteratif)

Menggunakan perulangan `for`. Data diperiksa satu per satu dari awal sampai nama ditemukan atau data habis.

```java
public int[] search(List<String[]> data, String target) {
    int count = 0;
    for (int i = 0; i < data.size(); i++) {
        count++;
        if (data.get(i)[0].compareToIgnoreCase(target) == 0) {
            return new int[]{i, count};
        }
    }
    return new int[]{-1, count};
}
```

Tiap iterasi berbiaya konstan (satu perbandingan nama). Memori tambahan hanya variabel `count` dan `i`, sehingga O(1).

### 4.2 Binary Search (Rekursif)

Data diurutkan dahulu. Fungsi `lowerBound` memanggil dirinya sendiri pada separuh data sampai menemukan posisi pertama yang namanya lebih besar atau sama dengan target. Base case-nya adalah `low >= high`.

```java
private int lowerBound(List<String[]> data, String target, int low, int high) {
    if (low >= high) {
        return low;
    }
    int mid = (low + high) / 2;
    count++;
    if (data.get(mid)[0].compareToIgnoreCase(target) < 0) {
        return lowerBound(data, target, mid + 1, high);
    }
    return lowerBound(data, target, low, mid);
}
```

Relasi rekurens: **T(n) = T(n/2) + c**, dengan T(0) = c₀. Setiap pemanggilan menambah satu frame pada call stack, sehingga memori stack O(log n), ditambah salinan data terurut O(n).

## 5. Cara Menjalankan Program

Prasyarat: JDK 25 (sesuai `pom.xml`) dan Maven. Jalankan dari folder `SearchingDataGame` agar `vgsales.csv` terbaca.

**Kompilasi**

```
mvn compile
```

**Aplikasi pencarian**

```
java -cp target/classes com.mycompany.searchingdatagame.Tampilan
```

**Benchmark**

```
java -cp target/classes com.mycompany.searchingdatagame.Benchmark
```

Benchmark menghasilkan `hasil_uji.csv` dan `grafik.png`. Waktu diambil sebagai median dari beberapa putaran pengukuran setelah pemanasan (warm-up) JVM.

## 6. Screenshot Program

Screenshot keluaran Linear Search
<img width="459" height="469" alt="image" src="https://github.com/user-attachments/assets/76f3b7fc-4bba-47ad-b858-3cb7f028b3d9" />

Screenshot keluaran Binary Search
<img width="493" height="468" alt="image" src="https://github.com/user-attachments/assets/a6bf5acb-92f1-4490-9ce7-30ec12383c04" />


Kedua algoritma menampilkan kumpulan data yang sama untuk kata kunci yang sama. Yang berbeda adalah urutan tampil dan jumlah perbandingannya.

Aplikasi memakai `searchPrefix` (nama yang diawali kata kunci): Linear Search selalu memeriksa n data, sedangkan Binary Search O(log n + k) dengan k = jumlah hasil. Benchmark mengukur `search` (nama persis).

## 7. Tabel dan Grafik Running Time

Pengujian memakai n baris pertama dataset. Worst case memakai nama yang tidak ada dan urutannya sebelum semua nama. Average case mencari nama yang ada secara acak. Best case memakai nama dengan perbandingan paling sedikit.

**Tabel 1. Hasil pengukuran worst case**

| n | Perbandingan Linear | Perbandingan Binary | Waktu Linear (ns) | Waktu Binary (ns) |
|---|---|---|---|---|
| 100 | 100 | 8 | 2.600,4 | 272,4 |
| 200 | 200 | 9 | 4.266,6 | 206,5 |
| 400 | 400 | 10 | 8.898,2 | 200,0 |
| 600 | 600 | 11 | 15.001,6 | 415,1 |
| 800 | 800 | 11 | 18.859,5 | 319,9 |
| 1000 | 1000 | 11 | 26.429,5 | 361,3 |

**Tabel 2. Hasil pengukuran average case**

| n | Perbandingan Linear | Perbandingan Binary | Waktu Linear (ns) | Waktu Binary (ns) |
|---|---|---|---|---|
| 100 | 49,5 | 7,8 | 1.549,0 | 336,3 |
| 200 | 93,2 | 8,7 | 2.256,6 | 443,3 |
| 400 | 187,1 | 9,7 | 4.706,5 | 456,9 |
| 600 | 280,7 | 10,3 | 7.170,8 | 603,7 |
| 800 | 368,1 | 10,7 | 9.911,2 | 481,5 |
| 1000 | 454,3 | 11,0 | 11.699,6 | 554,9 |

**Tabel 3. Hasil pengukuran best case**

| n | Perbandingan Linear | Perbandingan Binary | Waktu Linear (ns) | Waktu Binary (ns) |
|---|---|---|---|---|
| 100 | 1 | 7 | 44,3 | 315,8 |
| 200 | 1 | 8 | 44,4 | 360,4 |
| 400 | 1 | 9 | 40,9 | 418,6 |
| 600 | 1 | 10 | 40,8 | 404,1 |
| 800 | 1 | 10 | 33,5 | 344,5 |
| 1000 | 1 | 10 | 33,6 | 200,4 |

![Grafik running time Linear Search dan Binary Search](grafik.png)

## 8. Tabel Kelas Kompleksitas

| Versi | Kasus | Kondisi input | T(n) | Big-O / Notasi |
|---|---|---|---|---|
| Linear (iteratif) | Best case | Target di posisi pertama | T(n) = c₁ | Θ(1) |
| Linear (iteratif) | Average case | Target ada, posisi acak | T(n) = c·(n+1)/2 | Θ(n), O(n) |
| Linear (iteratif) | Worst case | Target tidak ada | T(n) = c·n + c₂ | Θ(n), O(n) |
| Binary (rekursif) | Best case | Jalur pencarian terpendek | T(n) = c·log₂ n + c₀ | Θ(log n), O(log n) |
| Binary (rekursif) | Average case | Target ada, posisi acak | T(n) = T(n/2) + c = c·log₂ n + c₀ | Θ(log n), O(log n) |
| Binary (rekursif) | Worst case | Jalur pencarian terpanjang | T(n) = T(n/2) + c = c·log₂ n + c₀ | Θ(log n), O(log n) |

**Kompleksitas memori:** Linear Search O(1). Binary Search O(log n) untuk call stack dan O(n) untuk salinan data terurut.

**Dasar analisis.** Linear Search paling banyak memeriksa seluruh n data. Binary Search membagi ruang pencarian menjadi separuh pada setiap panggilan, sehingga kedalamannya sekitar log₂ n. Sorting awal berbiaya O(n log n).

## 9. Analisis Perbandingan Teori vs Hasil Percobaan

**Jumlah perbandingan.** Pada worst case, Linear Search tepat sama dengan n. Binary Search hanya naik dari 8 menjadi 11 saat n naik 10 kali lipat, sesuai pertumbuhan logaritmik. Linear average sedikit di bawah teori (454,3 dibanding 500,5 pada n = 1000), kemungkinan karena ada nama ganda sehingga pencarian berhenti di kemunculan pertama.

**Running time.** Waktu Linear Search (average dan worst) naik hampir sebanding dengan n. Namun ada dua catatan:

- Waktu Binary Search naik turun, misalnya best case 418,6 ns (n = 400) dan 200,4 ns (n = 1000). Ini kemungkinan berasal dari optimisasi JIT, cache, dan noise pengukuran. Karena itu jumlah perbandingan lebih tepat dipakai sebagai bukti kompleksitas.
- Pada n = 1000, Binary Search sekitar 21 kali lebih cepat pada average case dan 73 kali pada worst case.

**Best case.** Linear Search Θ(1) karena cukup satu perbandingan. Binary Search tetap Θ(log n), karena `lowerBound` tidak berhenti saat nama ditemukan di tengah.

**Biaya sorting.** Waktu sorting naik dari 27.100 ns (n = 100) menjadi 551.400 ns (n = 1000). Pada average case, biaya ini tertutup setelah kira-kira 23 pencarian (n = 100) dan 50 pencarian (n = 1000).

**Memori.** Linear Search lebih hemat karena tidak membutuhkan salinan data maupun call stack rekursif.

**Kesimpulan.** Hasil percobaan mendukung analisis teori: Linear Search berkompleksitas Θ(n) dan Binary Search Θ(log n) pada average dan worst case. Binary Search unggul untuk pencarian berulang, sedangkan Linear Search cocok untuk data yang jarang dicari.

## 10. Referensi

1. Cormen, T. H., Leiserson, C. E., Rivest, R. L., & Stein, C. *Introduction to Algorithms*, 4th ed. MIT Press, 2022.
2. Levitin, A. *Introduction to the Design and Analysis of Algorithms*, 3rd ed. Pearson, 2012.
3. Knuth, D. E. *The Art of Computer Programming, Vol. 3: Sorting and Searching*, 2nd ed. Addison-Wesley, 1998.
4. Oracle. *Java SE Documentation*. https://docs.oracle.com/en/java/
