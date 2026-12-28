# Money Tracker

Aplikasi pencatat pemasukan dan pengeluaran pribadi untuk Android,
dibuat dengan Kotlin. Data tersimpan secara lokal di perangkat —
tidak perlu koneksi internet.

## Fitur

- Tambah transaksi pemasukan dan pengeluaran dengan kategori
- Ringkasan saldo, total pemasukan, dan total pengeluaran otomatis
- Riwayat transaksi dengan fitur hapus (tahan lama pada item)
- Filter transaksi per bulan (navigasi geser bulan)
- Grafik pie chart breakdown pengeluaran per kategori
- Penyimpanan data lokal, tidak hilang saat aplikasi ditutup

## Teknologi

- Kotlin
- Android Views (XML layout) + ViewModel + LiveData
- SharedPreferences (penyimpanan lokal berbasis JSON)
- MPAndroidChart (grafik pie chart)

## Struktur Proyek

\```
app/src/main/java/com/example/moneytracker/
├── Transaction.kt                  # Model data satu transaksi
├── Categories.kt                   # Daftar & warna kategori
├── TransactionStore.kt             # Baca/tulis data ke SharedPreferences
├── MoneyViewModel.kt               # State management (saldo, filter bulan, grafik)
├── MainActivity.kt                 # Layar utama: header saldo, dialog tambah transaksi
├── MainPagerAdapter.kt             # Penghubung ViewPager2 ke 2 tab
├── TransactionListFragment.kt      # Tab Riwayat
├── TransactionChartFragment.kt     # Tab Grafik
└── TransactionAdapter.kt           # Adapter RecyclerView daftar transaksi

app/src/main/res/layout/
├── activity_main.xml
├── fragment_list.xml
├── fragment_chart.xml
├── item_transaction.xml
└── dialog_add_transaction.xml
\```

## Cara Menjalankan

1. Clone repository ini:
   \```
   git clone https://github.com/yusranassyafa234-stack/money-tracker.git
   \```
2. Buka folder hasil clone di Android Studio (**File > Open**).
3. Tunggu Gradle sync selesai (membutuhkan koneksi internet untuk
   mengunduh dependency, termasuk MPAndroidChart dari JitPack).
4. Jalankan di emulator atau HP fisik (tombol Run / Shift+F10).

**Minimum SDK:** Android 7.0 (API 24)

## Anggota Kelompok

| Nama | NIM | Bagian |
|---|---|---|
| Yusran Assyafa| 24091009 | Data & State |
| Siti Fatihaturrohmah Dewi| 24091005 | Tampilan Utama & Riwayat |
| Eggy Religiana Nurul Islami| 24091008 | Grafik & Layout |
