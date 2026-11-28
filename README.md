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

![Aplikasi kosong](docs/01-kosong.png)
![Aplikasi berisi data](docs/02-data.png)
![Pesan error validasi](docs/03-error.png)
![Scene Builder](docs/04-scene-builder.png)

## Bukti Model Bersih

Perintah: `grep -rn "javafx\|javax.swing" src/main/java/com/unpri/charactermanager/model`
Windows PowerShell: `Select-String -Path "src\main\java\com\unpri\charactermanager\model\*.java" -Pattern "javafx|javax.swing"`
Hasil: (kosong)

## Tabel Uji

| No | Input | Hasil diharapkan | Hasil nyata | Lapisan yang menangkap |
|----|-------|------------------|-------------|------------------------|
| 1 | Nama kosong | Pesan "Nama wajib diisi" | [isi] | Model / Controller |
| 2 | Level 0 | Pesan level tidak valid | [isi] | [isi] |
| 3 | Level 100 | Pesan level tidak valid | [isi] | [isi] |
| 4 | Level berupa huruf ("abc") | Pesan level harus bilangan bulat | [isi] | [isi] |
| 5 | Level dikosongkan | Pesan level harus bilangan bulat | [isi] | [isi] |
| 6 | Nama hanya spasi | Pesan "Nama wajib diisi" | [isi] | [isi] |
| 7 | Nama sudah dipakai | Pesan nama sudah dipakai | [isi] | [isi] |
| 8 | Data valid | Kartu muncul, jumlah dan rata-rata level diperbarui | [isi] | [isi] |
| 9 | Tombol Reset | Input dan pesan dikosongkan | [isi] | [isi] |
| 10 | [kasus sendiri] | [isi] | [isi] | [isi] |

## Kolaborasi Git

- Merge strategy: [Squash and merge / Merge commit]
- Aturan: tidak ada commit langsung ke `main` (kecuali commit kontrak awal)
- Pull Request yang sudah merged:
  - [PR #1 judul](url)
  - [PR #2 judul](url)
  - [PR #3 judul](url)

## Pembagian Kerja

- Model Manager (Luna Tri Sandi): [uraian singkat]
- View Manager (Nazwa Haqqi Nasution): [uraian singkat]
- Controller Manager (Jopi Chan): [uraian singkat]

## Analisis Individu (Google Docs, Bagian E di AP22)

- Luna Tri Sandi: [link]
- Nazwa Haqqi Nasution: [link]
- Jopi Chan: [link]