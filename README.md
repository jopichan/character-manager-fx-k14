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