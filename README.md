# Bank Sampah

Aplikasi Android untuk manajemen pengelolaan sampah (Bank Sampah) yang membantu pengguna dalam mencatat setoran sampah, melihat jenis sampah, dan memantau riwayat transaksi secara digital.

## 🚀 Fitur Utama

*   **Input Data Setoran**: Memudahkan pengguna untuk mencatat setoran sampah baru.
*   **Daftar Jenis Sampah**: Informasi mengenai berbagai kategori sampah yang dapat diolah.
*   **Riwayat Transaksi**: Pantau semua histori penyetoran sampah yang telah dilakukan.
*   **Integrasi Peta**: Menggunakan Google Maps untuk fitur lokasi (jika tersedia).
*   **Penyimpanan Lokal**: Menggunakan Room Database untuk performa yang cepat dan akses offline.

## 🛠️ Tech Stack

*   **Language**: [Kotlin](https://kotlinlang.org/)
*   **Architecture**: MVVM (Model-View-ViewModel)
*   **Database**: [Room Persistence Library](https://developer.android.com/training/data-storage/room)
*   **Asynchronous**: [RxJava3](https://github.com/ReactiveX/RxJava) & [RxAndroid](https://github.com/ReactiveX/RxAndroid)
*   **Networking**: [Retrofit](https://square.github.io/retrofit/) & Gson
*   **Lifecycle**: LiveData, ViewModel, Lifecycle-runtime
*   **Maps**: Google Play Services Maps & Location
*   **UI Components**: Material Design, ConstraintLayout

## 📋 Persyaratan Sistem

*   Android Studio Ladybug | 2024.2.2 atau lebih baru.
*   JDK 11 atau 17.
*   Minimum SDK: 24 (Android 7.0 Nougat).
*   Target SDK: 34 (Android 14).

## 🔧 Instalasi

1.  Clone repository ini:
    ```bash
    git clone https://github.com/rafaelsitompoel/BankSampah.git
    ```
2.  Buka project di **Android Studio**.
3.  Tunggu proses **Gradle Sync** selesai.
4.  Jalankan aplikasi di Emulator atau Perangkat Fisik.

## 📁 Struktur Proyek (Ringkasan)

*   `app/src/main/java/.../database`: Konfigurasi Room Database (AppDatabase, DAO).
*   `app/src/main/java/.../model`: Model data aplikasi.
*   `app/src/main/res/layout`: File XML untuk tata letak antarmuka pengguna.

## 💰 Support & Donasi

Jika aplikasi ini bermanfaat bagi Anda, Anda dapat memberikan dukungan melalui:
*   **Saweria**: [https://saweria.co/rafaelsitompul](https://saweria.co/rafaelsitompul)

---
Dikembangkan oleh **Rafael Sitompoel**
