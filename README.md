# Tugas Harian

Aplikasi Android untuk mencatat tugas harian beserta prioritasnya.

## Cara Menjalankan
1. Clone repository ini.
2. Buka di Android Studio dan tunggu Gradle Sync selesai.
3. Sambungkan HP atau emulator, lalu klik Run.

## Alur Data
Event → ViewModel → Repository → State

1. Pengguna menekan Simpan, lalu UI mengirim event ke ViewModel.
2. ViewModel memeriksa judul, lalu meminta Repository menyimpan tugas.
3. Repository memperbarui daftar tugas (StateFlow).
4. ViewModel memperbarui UiState, lalu layar menampilkan data terbaru.

## Mengapa UI Tidak Memanggil Repository
UI hanya bertugas menampilkan data dan mengirim tindakan pengguna. Urusan data dipegang oleh Repository. ViewModel menjadi perantara di antara keduanya. Aturan seperti "judul tidak boleh kosong" cukup ditulis di ViewModel. Dengan begitu, sumber data bisa diganti tanpa mengubah tampilan. Kode juga lebih rapi dan mudah diperbaiki.

## Screenshot
### Daftar terisi
![Daftar](daftar.jpeg)
### Validasi gagal
![Validasi](validasi.jpeg)
### Setelah layar diputar
![Rotasi](rotasi.jpeg)
