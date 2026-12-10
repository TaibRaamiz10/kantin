# Kantin KVKS

PWA menu ringkas untuk Kantin Kolej Vokasional Kuala Selangor. Aplikasi ini memaparkan tarikh semasa dan contoh menu berserta harga dalam Ringgit Malaysia.

## Kandungan

- Manifest dengan nama, ikon 192 x 192 dan 512 x 512, skop, serta tetapan paparan aplikasi.
- Service worker yang menyimpan app shell untuk paparan luar talian.
- Halaman dasar privasi di `privasi.html` untuk pautan senarai Google Play.
- Pembungkus Android WebView di folder `app/`.

## Terbitkan PWA

Terbitkan kandungan repo ini melalui GitHub Pages. URL yang disetkan dalam pembungkus Android ialah <https://taibraamiz10.github.io/kantin/>. Selepas terbit, semak URL tersebut dan jalankan semakan di PWABuilder.

## Maklumat senarai Google Play

- **Nama:** Menu Kantin KVKS
- **Huraian pendek:** Semak menu dan harga kantin KVKS Kuala Selangor setiap hari.
- **Kategori dicadangkan:** Food & Drink
- **Dasar privasi:** `https://taibraamiz10.github.io/kantin/privasi.html`

Huraian penuh yang boleh digunakan:

> Kantin KVKS memudahkan warga Kolej Vokasional Kuala Selangor menyemak contoh menu dan harga kantin. Aplikasi ini memaparkan menu dalam Ringgit Malaysia dan tarikh semasa. App shell disimpan pada peranti supaya halaman asas boleh dibuka ketika luar talian.
>
> Ciri utama:
> - Lihat senarai menu kantin.
> - Semak harga dalam Ringgit Malaysia.
> - Lihat tarikh semasa dalam Bahasa Melayu.
> - Buka app shell tanpa sambungan internet selepas lawatan pertama.

Semak dan kemas kini menu serta harga contoh sebelum penerbitan awam.

## Pakej Android

Gunakan URL PWA di atas dalam PWABuilder dan pilih pakej Android untuk Google Play. Simpan AAB dan kunci tandatangan di lokasi peribadi di luar repo. Jangan commit fail AAB, APK, keystore, kata laluan, atau maklumat kunci.
