# 🃏 The 24-Point Card Game

Game kartu matematika berbasis Java Swing yang menantang kemampuan berpikir cepat dan perhitungan matematis Anda!

## 📋 Daftar Isi
- [Tentang Game](#-tentang-game)
- [Cara Bermain](#-cara-bermain)
- [Aturan Game](#-aturan-game)
- [Instalasi](#-instalasi)
- [Cara Menjalankan](#-cara-menjalankan)
- [Contoh Permainan](#-contoh-permainan)
- [Tips & Trik](#-tips--trik)
- [Troubleshooting](#-troubleshooting)

---

## 🎮 Tentang Game

**24-Point Card Game** adalah permainan puzzle matematika di mana Anda harus membuat ekspresi matematika dari 4 kartu yang diberikan secara acak untuk menghasilkan angka **24**.

### Fitur:
- ✨ Interface GUI yang user-friendly dengan Java Swing
- 🎲 Sistem shuffle kartu acak dari 52 kartu (tanpa Joker)
- ✅ Validasi otomatis untuk ekspresi matematika
- 🎯 Feedback real-time (Correct/Incorrect)
- 🔄 Unlimited shuffle untuk tantangan baru

---

## 🎯 Cara Bermain

### Langkah-langkah:

1. **Lihat 4 Kartu yang Muncul**
   - Setiap kali game dimulai atau tombol "Shuffle" ditekan, 4 kartu acak akan ditampilkan
   - Perhatikan nilai setiap kartu

2. **Buat Ekspresi Matematika**
   - Gunakan keempat angka dari kartu tersebut
   - Sisipkan operator matematika (+, -, *, /) dan tanda kurung ()
   - Tujuan: hasil akhir harus = **24**

3. **Masukkan Ekspresi ke Text Field**
   - Ketik ekspresi di kolom "Enter an expression:"
   - Contoh: `(11 / 11 + 2) * 8`

4. **Klik Tombol "Verify" atau Tekan Enter**
   - Program akan memvalidasi ekspresi Anda
   - Jika benar, muncul pesan **"Correct"** (hijau)
   - Jika salah, muncul pesan error (merah)

5. **Shuffle untuk Kartu Baru**
   - Klik tombol **"Shuffle"** untuk mendapatkan 4 kartu baru
   - Ekspresi dan pesan akan otomatis di-reset

---

## 📜 Aturan Game

### Nilai Kartu:
| Kartu | Nilai |
|-------|-------|
| Ace (A) | 1 |
| 2-10 | Nilai nominal (2, 3, 4, ..., 10) |
| Jack (J) | 11 |
| Queen (Q) | 12 |
| King (K) | 13 |

### Aturan Wajib:
1. ✅ **Gunakan SEMUA 4 angka** - tidak boleh kurang atau lebih
2. ✅ **Setiap angka digunakan SEKALI** - tidak boleh diulang
3. ✅ **Hasil harus = 24** - tidak boleh lebih atau kurang
4. ✅ **Operator yang diperbolehkan**: `+` `-` `*` `/` `(` `)`

### Contoh BENAR ✅:
Kartu: **J♠ (11), K♥ (13), 2♦ (2), 8♣ (8)**

```
(11 / 11 + 2) * 8 = 24  ✅
(13 - 11) * 8 + 2 = 18  ❌ (bukan 24)
11 + 13 = 24            ❌ (tidak pakai semua angka)
```

---

## 💾 Instalasi

### Prasyarat:
- **Java Development Kit (JDK)** versi 8 atau lebih tinggi
- **VSCode** (opsional, bisa pakai IDE lain)
- **Extension Pack for Java** (untuk VSCode)

### Download & Setup:

1. **Install JDK**
   - Download dari: https://www.oracle.com/java/technologies/downloads/
   - Atau install OpenJDK: https://adoptium.net/

2. **Verifikasi Instalasi**
   ```bash
   java -version
   javac -version
   ```
   Harus menampilkan versi Java

3. **Download Project**
   - Clone atau download project ini
   - Struktur folder:
   ```
   playing-cards/
   ├── src/
   │   └── CardGame24.java
   └── images/ (opsional)
   ```

---

## 🚀 Cara Menjalankan

### Metode 1: Via Terminal/Command Prompt

```bash
# 1. Masuk ke folder src
cd src

# 2. Compile program
javac CardGame24.java

# 3. Run program
java CardGame24
```

### Metode 2: Via VSCode (Lebih Mudah)

1. Buka file `CardGame24.java`
2. Klik kanan → **"Run Java"**
3. Atau tekan **F5** (Debug mode)
4. Atau klik tombol ▶️ **Run** di pojok kanan atas

### Metode 3: Via IDE Lain (Eclipse, IntelliJ, NetBeans)

1. Import project sebagai Java project
2. Klik kanan pada `CardGame24.java`
3. Pilih **"Run As → Java Application"**

---

## 📝 Contoh Permainan

### Contoh 1:
**Kartu yang Muncul:** J♠ K♥ 2♦ 8♣  
**Nilai:** 11, 13, 2, 8

**Solusi yang Mungkin:**
```
(11 / 11 + 2) * 8 = 24  ✅
(13 - 11) * (8 + 2) = 20  ❌
8 * (13 - 11 - 2) = 0  ❌
```

### Contoh 2:
**Kartu yang Muncul:** 3♠ 5♥ 7♦ 9♣  
**Nilai:** 3, 5, 7, 9

**Solusi yang Mungkin:**
```
3 * 5 + 7 + 9 = 31  ❌
(9 - 7) * (3 + 5) = 16  ❌
(9 - 5) * (7 - 3) = 16  ❌
```
*Catatan: Tidak semua kombinasi kartu memiliki solusi!*

### Contoh 3:
**Kartu yang Muncul:** A♠ 2♥ 3♦ 4♣  
**Nilai:** 1, 2, 3, 4

**Solusi yang Mungkin:**
```
(1 + 2 + 3) * 4 = 24  ✅
1 * 2 * 3 * 4 = 24  ✅
4 * (2 + 3 + 1) = 24  ✅
```

---

## 💡 Tips & Trik

### Strategi Bermain:

1. **Cari Kombinasi Perkalian ke 24**
   - 24 = 1×24, 2×12, 3×8, 4×6
   - Coba bentuk salah satu kombinasi ini terlebih dahulu

2. **Gunakan Tanda Kurung dengan Cerdas**
   - Tanda kurung mengubah urutan operasi
   - Contoh: `(3 + 5) * 3 = 24` vs `3 + 5 * 3 = 18`

3. **Mulai dari Operasi Sederhana**
   - Coba penjumlahan/pengurangan dulu
   - Baru kombinasi dengan perkalian/pembagian

4. **Perhatikan Angka Besar**
   - Jika ada kartu King (13), Queen (12), atau Jack (11)
   - Sering perlu dikurangi atau dibagi terlebih dahulu

5. **Jangan Menyerah!**
   - Tidak semua kombinasi memiliki solusi
   - Jika stuck >2 menit, klik "Shuffle" untuk kartu baru

### Pola Umum yang Sering Muncul:
```
(a + b) * c + d = 24
(a - b) * (c + d) = 24
a * b * c - d = 24
(a * b + c) * d = 24
```

---

## 🔧 Troubleshooting

### Error: "javac not found"
**Solusi:**
- Install JDK terlebih dahulu
- Tambahkan Java ke PATH system
- Restart terminal/VSCode setelah install

### Error: "Could not find or load main class"
**Solusi:**
- Pastikan Anda ada di folder `src` saat run
- Compile ulang dengan `javac CardGame24.java`
- Cek apakah file `.class` sudah terbuat

### Error: "package does not exist"
**Solusi:**
- Hapus baris `package ...;` di awal file
- Atau sesuaikan nama package dengan struktur folder

### Pesan Error: "The numbers don't match"
**Penyebab:**
- Anda menggunakan angka yang tidak ada di kartu
- Atau menggunakan satu angka lebih dari sekali
- Atau tidak menggunakan semua 4 angka

**Solusi:**
- Pastikan ekspresi menggunakan SEMUA 4 angka dari kartu
- Setiap angka hanya digunakan SEKALI

### Pesan Error: "Incorrect result"
**Penyebab:**
- Ekspresi Anda valid tapi hasilnya bukan 24

**Solusi:**
- Cek kembali perhitungan Anda
- Gunakan kalkulator untuk memastikan
- Coba kombinasi operator yang berbeda

### Pesan Error: "Invalid expression"
**Penyebab:**
- Sintaks matematika salah
- Tanda kurung tidak seimbang
- Operator salah tempat

**Contoh Error:**
```
3 + + 5        ❌ (operator ganda)
(3 + 5 * 2     ❌ (kurung tidak tutup)
3 5 + 2        ❌ (tidak ada operator)
```

---

## 🎓 Informasi Tambahan

### Tentang Kartu:
Game ini menggunakan **52 kartu standar** (tanpa Joker) dengan urutan:
- **1-13**: Spades (♠)
- **14-26**: Hearts (♥)
- **27-39**: Diamonds (♦)
- **40-52**: Clubs (♣)

### Operator Matematika:
| Operator | Fungsi | Contoh |
|----------|--------|--------|
| + | Penjumlahan | 3 + 5 = 8 |
| - | Pengurangan | 8 - 3 = 5 |
| * | Perkalian | 3 * 4 = 12 |
| / | Pembagian | 12 / 3 = 4 |
| () | Tanda Kurung | (3 + 5) * 2 = 16 |

### Prioritas Operasi (Order of Operations):
1. **Tanda Kurung** `()`
2. **Perkalian dan Pembagian** `*` `/` (kiri ke kanan)
3. **Penjumlahan dan Pengurangan** `+` `-` (kiri ke kanan)

Contoh:
```
3 + 5 * 2 = 3 + 10 = 13  (perkalian dulu)
(3 + 5) * 2 = 8 * 2 = 16  (kurung dulu)
```

---

## 📞 Bantuan & Kontribusi

Jika menemukan bug atau ingin berkontribusi:
1. Buat issue di repository
2. Fork dan submit pull request
3. Atau hubungi developer

---

## 📄 Lisensi

Project ini dibuat untuk keperluan edukasi dan pembelajaran pemrograman Java.

---

## 🎉 Selamat Bermain!

Latih kemampuan matematika dan logika Anda dengan game yang menyenangkan ini. Jangan lupa challenge teman-teman Anda untuk bermain bersama!

**Happy Gaming! 🎮🃏**

---

*Last Updated: October 2025*  
*Version: 1.0*