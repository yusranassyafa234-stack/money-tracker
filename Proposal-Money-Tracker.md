# Proposal Proyek Akhir — Money Tracker

## 1. Identitas
- Nama aplikasi: Money Tracker — Pencatat Pemasukan dan Pengeluaran Pribadi
- Anggota (maksimal 3 orang):
  1. Yusran Assyafa - 24091009
  2. Siti Fatihaturrohmah Dewi - 24091005
  3. Eggy Religiana - 24091008
- Repository: https://github.com/yusranassyafa234-stack/money-tracker

## 2. Masalah dan Pengguna
- Pengguna: siapa saja yang ingin mengontrol keuangan harian/bulanan —
  misalnya mahasiswa dengan uang saku bulanan — dipakai setiap kali
  menerima uang (gaji, uang jajan, dsb.) atau setiap kali mengeluarkan
  uang (makan, transport, belanja).
- Masalah: pemasukan dan pengeluaran sering dicatat seadanya di
  memori atau catatan HP biasa yang tidak terstruktur, sehingga di
  akhir bulan tidak jelas uang habis untuk apa dan apakah pengeluaran
  sudah melebihi pemasukan.
- Solusi: aplikasi mencatat setiap transaksi dengan kategori yang
  jelas, menghitung saldo secara otomatis, memfilter data per bulan,
  dan menampilkan breakdown pengeluaran dalam bentuk grafik supaya
  pola pengeluaran langsung terlihat.

## 3. Fitur Utama (MoSCoW)
- Must have (maksimal 3-4):
  1. Tambah transaksi pemasukan dan pengeluaran (judul, jumlah,
     kategori) lewat dialog, dengan validasi input kosong/tidak valid.
  2. Daftar riwayat transaksi beserta ringkasan saldo, total
     pemasukan, dan total pengeluaran yang dihitung otomatis.
  3. Penyimpanan seluruh transaksi secara lokal (persisten) sehingga
     data tidak hilang saat aplikasi ditutup.
- Should have:
  - Kategori transaksi dengan daftar berbeda untuk pemasukan (Gaji,
    Bonus, Hadiah, Investasi, Lainnya) dan pengeluaran (Makanan,
    Transport, Belanja, Tagihan, Hiburan, Kesehatan, Pendidikan,
    Lainnya), masing-masing dengan warna tetap.
  - Navigasi per bulan (geser bulan sebelumnya/berikutnya) yang
    memfilter saldo, daftar, dan grafik sekaligus.
  - Hapus transaksi lewat tahan lama pada item di daftar, dengan
    dialog konfirmasi.
- Could have: grafik pie chart breakdown pengeluaran per kategori
  pada bulan yang sedang dipilih, lengkap dengan legenda dan total
  pengeluaran.
- Won't have (sengaja tidak dikerjakan): sinkronisasi cloud, akun
  dan login, multi mata uang, serta ekspor laporan ke PDF/Excel.
- Fitur eksploratif: tidak ada fitur yang memerlukan izin perangkat
  (kamera/lokasi/notifikasi) pada versi ini — seluruh fitur berjalan
  tanpa permission tambahan di luar izin bawaan aplikasi.

## 4. Sumber Data
- Sumber utama: lokal
- Bila lokal: `SharedPreferences` dengan nama file
  `money_tracker_prefs`, disimpan sebagai satu string JSON (array)
  pada key `transactions`, dengan struktur per transaksi: `id`,
  `title`, `amount`, `type` (`INCOME`/`EXPENSE`), `category`,
  `timestamp`. Key tambahan `next_id` dipakai sebagai penghasil ID
  unik otomatis (pengganti auto-increment database).
  Layar yang membaca: tab Riwayat, tab Grafik, dan header saldo di
  layar utama.
  Layar yang menulis: dialog Tambah Pemasukan/Pengeluaran (menambah),
  dan aksi hapus lewat tahan lama di tab Riwayat (menghapus).
- Bila API: tidak dipakai.
- Keadaan gagal:
  - Belum ada transaksi pada bulan terpilih: tab Riwayat menampilkan
    pesan "Belum ada transaksi bulan ini".
  - Belum ada pengeluaran pada bulan terpilih: tab Grafik
    menyembunyikan chart dan menampilkan pesan "Belum ada
    pengeluaran bulan ini".
  - Input judul/jumlah kosong atau jumlah ≤ 0: penyimpanan dibatalkan,
    muncul pesan Toast penjelasan, dialog tidak tertutup sampai
    diperbaiki.
  - Data lama dari sebelum fitur kategori ditambahkan (tidak punya
    field `category`): otomatis dianggap kategori "Lainnya" saat
    dibaca, tanpa membuat aplikasi crash.

## 5. Sketsa Layar dan Alur Navigasi
- Layar 1 Beranda (tab Riwayat): header saldo, total pemasukan, dan
  total pengeluaran bulan berjalan; navigasi geser bulan; tombol
  "+ Pemasukan" dan "- Pengeluaran"; daftar transaksi (judul,
  kategori, tanggal, jumlah dengan warna hijau/merah).
- Layar 2 Grafik (tab): pie chart breakdown pengeluaran per kategori
  pada bulan terpilih, beserta legenda warna dan total pengeluaran.
- Layar 3 Dialog Tambah Transaksi: kolom keterangan, kolom jumlah,
  dropdown kategori (otomatis menyesuaikan tipe pemasukan/pengeluaran
  yang dipilih sebelumnya), tombol Simpan dan Batal.
- Alur: Layar 1 dan Layar 2 adalah dua tab dalam satu layar yang sama
  (bisa digeser atau diketuk tab-nya, tidak berpindah Activity).
  Layar 1 --tombol "+ Pemasukan"/"- Pengeluaran"--> Layar 3 (muncul
  sebagai popup); Layar 3 --Simpan atau Batal--> kembali ke Layar 1
  dengan data yang otomatis ter-update di kedua tab. Tidak ada layar
  buntu.
- Lampiran sketsa: [tempel foto/gambar sketsa 3 layar di sini]

## 6. Rencana Kerja dan Pembagian Tugas

| Minggu | Fokus | Target | Bukti selesai |
|---|---|---|---|
| P13 | Proposal | Proposal disetujui, repository dibuat, kerangka aplikasi (struktur project, model data) ter-commit | Dokumen proposal + commit awal di repository |
| P14 | Pengembangan | Tiga layar (Riwayat, Grafik, dialog Tambah) terhubung; penyimpanan lokal berfungsi; tambah, hapus, kategori, filter bulan, dan grafik berjalan di HP asli | Aplikasi terpasang dan berjalan di HP; commit berkala per bagian |
| P15 | Pengujian | Uji input kosong/tidak valid, daftar kosong, pengeluaran kosong, kompatibilitas data lama tanpa kategori; perbaiki temuan | Catatan hasil uji (lolos/gagal) + perbaikan ter-commit |
| P16 | UAS presentasi/demo | Demo langsung: tambah transaksi, lihat saldo & riwayat, geser bulan, lihat grafik; laporan akhir | Demo di HP + laporan akhir terkumpul |

Pembagian tugas (per bagian aplikasi, agar tiap anggota punya berkas
sendiri dan konflik commit kecil):
1. [Nama]: penyimpanan data dan state (`Transaction.kt`,
   `TransactionStore.kt`, `MoneyViewModel.kt`), pemilik repository
   dan penggabungan commit.
2. [Nama]: tampilan utama dan daftar riwayat (`MainActivity.kt`,
   `MainPagerAdapter.kt`, `TransactionListFragment.kt`,
   `TransactionAdapter.kt`), dialog tambah transaksi, serta kategori
   (`Categories.kt`).
3. [Nama]: grafik dan filter bulan (`TransactionChartFragment.kt`,
   navigasi bulan di `MoneyViewModel`), layout (`activity_main.xml`,
   `fragment_list.xml`, `fragment_chart.xml`, `item_transaction.xml`,
   `dialog_add_transaction.xml`), serta pencatatan hasil pengujian P15.

Setiap anggota commit dari akun GitHub sendiri dan siap menjelaskan
bagian yang ia pegang saat demo.

## 7. Risiko dan Rencana Cadangan
1. Risiko: versi Gradle, Android Gradle Plugin (AGP), atau Android
   Studio yang dipakai anggota berbeda sehingga proyek gagal
   sinkronisasi atau gagal dibangun di komputer lain (pernah terjadi
   saat pengembangan: error `AttributePrefixUnbound` akibat namespace
   XML yang belum dideklarasikan, dan kegagalan resolve dependency
   grafik dari JitPack).
   Cadangan: versi Gradle dan plugin dicatat di README repository dan
   tidak diubah tanpa kesepakatan; proyek diuji di-clone dan dibuka
   dari awal di komputer anggota lain sebelum P14 berakhir; pastikan
   koneksi internet tersedia saat sync pertama kali karena ada
   dependency pihak ketiga (MPAndroidChart).
2. Risiko: konflik penggabungan (merge conflict) di Git karena tiga
   anggota mengubah berkas yang sama, terutama
   `AndroidManifest.xml`, `activity_main.xml`, dan `build.gradle`.
   Cadangan: pembagian tugas dibuat per berkas sesuai tabel di atas;
   setiap anggota selalu pull sebelum mulai bekerja dan commit kecil
   dengan sering; berkas bersama hanya diubah satu anggota pada satu
   waktu dan diberi tahu ke kelompok.
3. Risiko: perubahan struktur data transaksi (menambah field baru di
   `Transaction.kt`, seperti saat menambah field `category`) membuat
   data lama yang sudah tersimpan tidak terbaca atau aplikasi crash.
   Cadangan: setiap pembacaan data lama memakai nilai bawaan saat
   field tidak ditemukan (pola yang sudah diterapkan pada `category`
   dengan default "Lainnya"), bukan memaksa field tersebut selalu ada.
