# Character Manager FX v0.7 — Kelompok K14

Migrasi Character Manager dari Swing (v0.6) ke JavaFX + FXML (v0.7).
Mata Kuliah Java Visual (SIH-6406) · UNPRI Prodi Sistem Informasi.

## Anggota dan Peran

| Nama | NIM | Peran | Username GitHub | Branch |
|------|-----|-------|-----------------|--------|
| Luna Tri Sandi | 253303621240 | Model Manager | Lunatrisandi | feature/model |
| Nazwa Haqqi Nasution | 253303621233 | View Manager | nazwa08 | feature/view |
| Jopi Chan (Ketua) | 253303621235 | Controller Manager | jopichan | feature/controller |

Peran dibagi lewat undian di kelas TP15.

## Teknologi
Java 17 · JavaFX 21 · Maven · Scene Builder · VS Code

## Cara Menjalankan
```
git clone https://github.com/jopichan/character-manager-fx-k14.git
cd character-manager-fx-k14
mvn javafx:run
```

## Struktur Project

```
src/main/java/com/unpri/charactermanager/
  CharacterManagerApp.java
  model/        (Model Manager)
  view/         (CharacterController — Controller Manager)
src/main/resources/com/unpri/charactermanager/view/
  CharacterView.fxml   (View Manager)
```

## Alur MVC (tombol Simpan)

View (klik Simpan) -> Controller.handleSave() -> Model.addCharacter()
-> Controller.refreshList() -> View (kartu dan bar status diperbarui)

## Screenshot

![Aplikasi kosong](docs/Aplikasikosong.png)
![Aplikasi berisi data](docs/Aplikasiberisidata.png)
![Pesan error validasi](docs/Pesanerrorvalidasi.png)
![Scene Builder](docs/SceneBuilder.png)

## Bukti Model Bersih

Perintah: `grep -rn "javafx\|javax.swing" src/main/java/com/unpri/charactermanager/model`
Windows PowerShell: `Select-String -Path "src\main\java\com\unpri\charactermanager\model\*.java" -Pattern "javafx|javax.swing"`
Hasil: (kosong)

## Tabel Uji

| No | Input | Hasil diharapkan | Hasil nyata | Lapisan yang menangkap |
|----|-------|------------------|-------------|------------------------|
| 1 | Nama kosong | Pesan "Nama wajib diisi" | Pesan "Nama wajib diisi" muncul| Controller |
| 2 | Level 0 | Pesan level tidak valid | Pesan "Level harus antara 1-99" muncul | Model |
| 3 | Level 100 | Pesan level tidak valid |Pesan "Level harus antara 1-99" muncul | Model |
| 4 | Level berupa huruf ("abc") | Pesan level harus bilangan bulat | Pesan "Level harus berupa angka" muncul | Controller|
| 5 | Level dikosongkan | Pesan level harus bilangan bulat | Pesan "Level harus berupa angka" muncul | Conroller |
| 6 | Nama hanya spasi | Pesan "Nama wajib diisi" | Pesan "Nama wajib diisi" muncul | Cotroller |
| 7 | Nama sudah dipakai | Pesan nama sudah dipakai | Pesan "Nama sudah dipakai" muncul | Model + Controller|
| 8 | Data valid | Kartu muncul, jumlah dan rata-rata level diperbarui | Berhasil, kartu ditambahkan dan statistik berubah| Model + Controller + View |
| 9 | Tombol Reset | Input dan pesan dikosongkan | Form berhasil direset | Controller |
| 10 | Tekan Enter pada field nama | Sama seperti klik Simpan | Data tersimpan tanpa klik tombol | View + Controller |

## Kolaborasi Git

- Merge strategy: [Squash and merge / Merge commit]
- Aturan: tidak ada commit langsung ke `main` (kecuali commit kontrak awal)
- Pull Request yang sudah merged:
  - [PR #1 feat(model): implementasi Model v0.7] 
  - [PR #2 feat(view): create Character Manager JavaFX interface] 
  - [PR #3 feat(controller): add Controller skeleton]

## Pembagian Kerja

- Model Manager (Luna Tri Sandi): [uModel Manager (Luna Tri Sandi): Menyalin dan mengelola package model (Character, CharacterType, CharacterManager), memastikan aturan bisnis tetap sama seperti versi Swing v0.6, serta mengimplementasikan perhitungan rata-rata level.]
- View Manager (Nazwa Haqqi Nasution): [View Manager (Nazwa Haqqi Nasution): Mendesain antarmuka JavaFX menggunakan Scene Builder, membuat CharacterView.fxml, mengatur layout, fx:id, dan onAction sesuai CONTRACT.md.]
- Controller Manager (Jopi Chan): [Controller Manager (Jopi Chan): Mengimplementasikan CharacterController, menangani validasi input, penyimpanan karakter, pembaruan daftar karakter, statistik, tombol Reset, serta integrasi Model dan View melalui CharacterManagerApp.]

## Analisis Individu (Google Docs, Bagian E di AP22)

- Luna Tri Sandi: [https://1drv.ms/w/c/a197bb3390d52b1d/IQACrk2Tjye6TpWO8yhZ7N6kAWBoZs49crNfRm_PXgVFqSA?e=VffQR2]
- Nazwa Haqqi Nasution: [https://1drv.ms/w/c/4c356e610a8583e8/IQDoijYArKeFSY6abcqCSie2AWM9zHngZAm37pltBn9DDgY?e=ZitVCc]
- Jopi Chan: [https://1drv.ms/w/c/a197bb3390d52b1d/IQACrk2Tjye6TpWO8yhZ7N6kAWBoZs49crNfRm_PXgVFqSA?e=dyvZVS]

---

## TP19 — Event Handling: Mouse, Key, Listener & Analisis MVC

### 1. Screenshot Implementasi

#### 1.1 Counter Nama Aktif
Menampilkan jumlah karakter nama yang diketik secara langsung. Counter berubah mengikuti input pengguna dengan format `n/20`.

![Counter Nama Aktif](Screenshot/TP19-counter.png.jpg)

#### 1.2 Event Mouse Hover
Kartu karakter mengalami perubahan warna ketika pointer mouse diarahkan ke kartu. Efek hover tidak menghilangkan tampilan kartu yang sedang dipilih.

![Kartu Hover](Screenshot/TP19-hover.png.jpg)

#### 1.3 Kartu Terpilih dan Status
Pengguna dapat memilih kartu karakter dengan klik mouse. Kartu terpilih ditandai dengan border berwarna emas dan tombol Delete menjadi aktif.

![Kartu Terpilih](Screenshot/TP19-selected.png.jpg)

#### 1.4 Filter Role Aktif
Pengguna dapat menyaring karakter berdasarkan role. Header menampilkan jumlah karakter yang sesuai dengan filter dibandingkan jumlah seluruh karakter.

![Filter Role](Screenshot/TP19-filter.png.jpg)

### 2. Tabel Pengujian AP26

| No. | Aksi Pengujian | Hasil yang Diharapkan | Hasil Aktual |
|---|---|---|---|
| 1 | Mengetik nama karakter | Counter bertambah sesuai jumlah huruf | Lulus |
| 2 | Mengosongkan nama | Tombol Simpan menjadi nonaktif | Lulus |
| 3 | Mengetik setelah pesan error muncul | Pesan error dibersihkan | Lulus |
| 4 | Menekan tombol Reset | Form kembali kosong | Lulus |
| 5 | Menekan tombol ESC | Form dibersihkan | Lulus |
| 6 | Mengarahkan mouse ke kartu | Warna kartu berubah | Lulus |
| 7 | Mengarahkan mouse keluar dari kartu | Warna kartu kembali normal | Lulus |
| 8 | Mengeklik kartu | Kartu menjadi terpilih dan Delete aktif | Lulus |
| 9 | Mengeklik kartu yang sudah terpilih | Pilihan kartu dibatalkan | Lulus |
| 10 | Memilih role WARRIOR | Hanya karakter WARRIOR ditampilkan | Lulus |
| 11 | Mengaktifkan filter role | Header menampilkan n dari total karakter | Lulus |
| 12 | Double-click kartu karakter | Nama karakter disalin ke kolom Nama | Lulus |
| 13 | Double-click kartu karakter | Fokus berpindah ke kolom Nama | Lulus |
| 14 | Mengeklik tombol Delete | Karakter terpilih dihapus melalui Model | Lulus |
| 15 | Menekan Ctrl + Enter | Karakter disimpan tanpa mengeklik tombol Simpan | Lulus |

### 3. Regression Test JavaFX v0.7

Regression test dilakukan untuk memastikan fitur dasar dari Sprint 7 tetap berjalan setelah penambahan event handling pada Sprint 8.

| No. | Fitur | Hasil Pengujian | Keterangan |
|---|---|---|---|
| 1 | Menjalankan aplikasi JavaFX | Lulus | Aplikasi berhasil dijalankan |
| 2 | Menampilkan daftar karakter | Lulus | Kartu karakter tampil |
| 3 | Menambahkan karakter | Lulus | Karakter baru masuk ke daftar |
| 4 | Validasi nama kosong | Lulus | Pesan validasi ditampilkan |
| 5 | Validasi panjang nama | Lulus | Nama harus 3–20 karakter |
| 6 | Validasi level | Lulus | Model membatasi level 1–99 |
| 7 | Tombol Reset | Lulus | Form dikosongkan |
| 8 | Statistik karakter | Lulus | Jumlah dan rata-rata level ditampilkan |

### 4. Handler Map

Tabel berikut menunjukkan hubungan event, node JavaFX, cara pendaftaran event, dan method yang menangani event tersebut.

| Event | Node | Cara Mendaftar | Method |
|---|---|---|---|
| ActionEvent | saveButton | FXML `onAction` | handleSave() |
| ActionEvent | Reset Button | FXML `onAction` | handleReset() |
| ActionEvent | deleteButton | FXML `onAction` | handleDelete() |
| ActionEvent | filterCombo | FXML `onAction` | handleFilter() |
| KeyEvent | nameField | setOnKeyPressed() | handleNameKey() |
| MouseEvent | Character Card | setOnMouseEntered() | Lambda hover |
| MouseEvent | Character Card | setOnMouseExited() | Lambda hover |
| MouseEvent | Character Card | setOnMouseClicked() | selectCard() dan logika double-click |
| ChangeListener | nameField.textProperty() | addListener() | nameListener |

### 5. Fitur Tambahan yang Dikembangkan

Selain fitur utama yang diminta dalam tugas, aplikasi memiliki fitur tambahan berupa **Ctrl + Enter untuk menyimpan karakter**.

Fitur ini memudahkan pengguna menyimpan karakter tanpa harus mengeklik tombol Simpan. Event keyboard diperiksa melalui method `handleNameKey()` menggunakan `KeyCode.ENTER` dan `event.isControlDown()`.

Fitur ini ditangani oleh Controller karena Controller bertanggung jawab memproses event pengguna dan menghubungkannya dengan proses penyimpanan pada Model.

### 6. Analisis MVC

Analisis mengenai JavaFX Event Handling, EventHandler dan ChangeListener, event capturing dan bubbling, penerapan MVC, serta alur penyimpanan karakter dijelaskan dalam dokumen Google Docs berikut.

**Link Google Docs Bagian D:**

https://docs.google.com/document/d/1sRPfgkLi2-zPvxQl36wqZ28YUUnRkqZ4/edit?usp=sharing&ouid=105729337920230998544&rtpof=true&sd=true