A. 

1. Apa itu Algoritma Euclid?
Algoritma Euclid adalah metode untuk mencari Faktor Persekutuan Terbesar (FPB) dari dua bilangan bulat. 

2. Algoritma Euclid (FPB) mencari Faktor Persekutuan Terbesar dua bilangan dengan cara membagi berulang: FPB(a, b) = FPB(b, a mod b), berhenti saat sisa = 0. Bilangan terakhir yang tersisa adalah FPB-nya.

Contoh: FPB(48, 18) → (18, 12) → (12, 6) → (6, 0) = 6

3. Intinya FPB dua bilangan tidak berubah jika bilangan yang lebih besar diganti dengan sisa pembagiannya terhadap bilangan yang lebih kecil.

B. 

Kelebihan dan Kekurangan

1. Kelebihan:

Sangat efisien dan sederhana diimplementasikan
Tidak memerlukan faktorisasi bilangan prima
Hemat memori (versi iteratif)

2. Kekurangan:

Operasi modulo bisa relatif lambat pada bilangan sangat besar (alternatifnya: algoritma Stein/binary GCD)
Hanya menghasilkan FPB, bukan faktor-faktor lainnya