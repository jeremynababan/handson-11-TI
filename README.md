**Nama:** Jeremy F Partogu Nababan

**NIM:** 2481040

**Kelas: Teknik Informatika**

**Mata Kuliah:** Pemrograman Berorientasi Objek

## Catatan Pembelajaran

1. Latihan ISP (Interface Segregation Principle)

Di latihan ini kita belajar kalau jangan bikin interface yang isinya kebanyakan fungsi, apalagi fungsi yang sebenarnya nggak dipakai semua sama class yang mengimplementasikan.

Di konteks latihan kita:
Awalnya ada satu interface besar semacam DocumentOperations yang isinya:

- read
- write
- print
- scan
- convert

Masalahnya:
Tidak semua dokumen butuh semuanya.
Contoh:

- ImageDocument hanya perlu read, display. Tidak perlu print, tidak perlu edit text.
- PdfDocument mungkin bisa read dan print, tapi tidak bisa edit.
- WordDocument bisa read, edit, print.
- Dan kita tidak bisa maksa semuanya implement function yang tidak mereka pakai.

Nah, ISP meminta kita memecah interface besar tersebut menjadi interface kecil-kecil seperti:

- Readable
- Editable
- Printable
- Scannable
- Convertible

Jadi tiap kelas dokumentasi cukup implement interface yang memang relevan buat dia.
Hasilnya:

1. kode lebih bersih
2. class tidak punya fungsi “kosong”
3. lebih fleksibel buat dikembangkan
---

2. Latihan DIP (Dependency Inversion Principle)

DIP itu ngajarin konsep bahwa kode high-level jangan langsung bergantung pada class konkret, tapi harus bergantung pada abstraction (interface).

Ibaratnya:

"Jangan bikin aktivitas penting yang cuma bisa jalan kalau satu orang tertentu hadir. Bikin sistemnya supaya siapapun yang kompeten bisa masuk."

Dalam latihan kita:

Awalnya, NotificationService langsung pakai:

- EmailSender
- SMSSender

Padahal kalau suatu saat mau nambah:

- WhatsAppSender
- PushNotificationSender
- DiscordSender
- TelegramSender

Kodenya bakal amburadul karena kita harus edit NotificationService tiap kali.
Itu melanggar DIP.

Solusinya kita bikin:

- Interface: MessageSender

- Class konkret: EmailSender, SmsSender, WhatsAppSender, dll.

- NotificationService hanya terima interface-nya, bukan class-nya.

Jadi:

- High-level (NotificationService) bergantung pada abstraksi

- Low-level (EmailSender, SMSSender, dll) juga bergantung pada abstraksi

Hasilnya:

1. Penambahan fitur gampang

2. Tidak perlu edit class yang sudah ada

3. Kode lebih mudah di-maintain

4. Pola ini sangat umum di dependency injection Spring / Angular
---

Kesimpulan Besar dari Dua Latihan

Dari dua latihan tadi, kita belajar hal penting tentang desain software:

- Kita jangan bikin class yang kegedean, kebanyakan fitur, atau maksa class lain implement hal yang tidak perlu.
(Itu fokus ISP)
- Kita jangan bikin class yang terlalu bergantung pada bentuk detail dari class lain.
(Itu fokus DIP)
- Sistem yang sehat itu modular, fleksibel, dan scalable.
- SOLID itu bukan buat gaya-gayaan, tapi bikin kode jangka panjang lebih enak dirawat.

Kalau diibaratkan:

- ISP: “Bagi tugas sesuai kebutuhan.”
- DIP: “Jangan terlalu nempel ke detail; nempel ke konsepnya saja.”
