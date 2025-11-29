# 📘 Kumpulan Contoh Program Java Swing

Repository ini berisi berbagai contoh program **Java Swing** yang digunakan sebagai bahan pembelajaran dasar hingga menengah pada pemrograman GUI berbasis desktop. Seluruh contoh dibuat menggunakan struktur project **Maven** dan dikembangkan dengan **IntelliJ IDEA**.

Java Swing merupakan library bawaan JDK sehingga **tidak memerlukan instalasi tambahan**. Selama JDK telah terpasang, seluruh contoh dapat dijalankan langsung.

---

## 🚀 Cara Menggunakan Repository Ini

### 🔍 1. Melihat Contoh Program
Kalian dapat melihat seluruh contoh melalui folder berikut:

👉 `src/main/java/org/example`  
🔗 https://github.com/MRamadhan000/Modul6JavaSwing/tree/main/src/main/java/org/example

Contoh program yang tersedia mencakup:
- Jendela dasar (JFrame)
- Tombol & aksi (JButton + ActionListener)
- Input teks (JTextField)
- Layout dasar Swing
- Komponen GUI lainnya

---

### 💾 2. Clone Repository

Jalankan perintah berikut untuk mendownload project:

```bash
git clone https://github.com/MRamadhan000/Modul6JavaSwing.git
```

Setelah proses clone selesai, buka folder project menggunakan **IntelliJ IDEA** atau IDE Java lain yang mendukung Maven.

---

## ▶️ Menjalankan Program

1. Pastikan **JDK 17 / 21** sudah terinstal
2. Buka project dengan IntelliJ IDEA
3. Tunggu hingga Maven selesai mendownload dependency
4. Buka folder:
   ```
   src/main/java/org/example
   ```
5. Pilih salah satu file contoh
6. Klik **Run ▶️**

Aplikasi GUI Swing akan muncul dalam bentuk jendela.

---

## 📂 Struktur Project

```
Modul6JavaSwing/
 └── src/
     └── main/
         └── java/
             └── org/
                 └── example/
                     ├── Main.java
                     ├── ContohButton.java
                     ├── ContohInput.java
                     └── (contoh lainnya)
```

---

## ❓ Mengapa Menggunakan Maven (Quickstart Archetype)?

Project ini menggunakan archetype **`maven-archetype-quickstart`** karena:

- Merupakan template Maven paling **sederhana dan ringan**
- Menghasilkan struktur folder **standar** untuk project Java
- Cocok untuk aplikasi desktop seperti Swing
- Tidak memasukkan konfigurasi web / framework yang tidak diperlukan
- Ideal untuk pembelajaran dan modul praktikum

Karena Java Swing adalah aplikasi desktop biasa, maka Maven Quickstart adalah pilihan yang paling tepat.

---

## 🎯 Tujuan Repository

Repository ini dibuat untuk:

- Menjadi referensi modul praktikum Java Swing
- Memberikan contoh implementasi GUI sederhana
- Memudahkan pemula memahami komponen utama Swing
- Menjadi dasar untuk pengembangan aplikasi desktop lebih lanjut