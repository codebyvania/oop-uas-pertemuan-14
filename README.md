# 🌟 **Laporan Praktikum PBO – Optimasi Sistem (Ubah Password & Download CSV)**
Project ini berisi implementasi fitur keamanan dan fungsionalitas pada aplikasi berbasis **Java Swing + JPA + PostgreSQL**.

---

## 📌 **Deskripsi Singkat**

Project ini fokus pada:

🔐 **Peningkatan keamanan fitur Ubah Password**
📥 **Penambahan fitur Download CSV**
🧩 **CRUD lengkap (Pasien & Treatment)**
🪟 **Desain GUI menggunakan Java Swing**
🗃 **Integrasi database menggunakan JPA**
📄 **Pembuatan Report dengan JasperReport**

---

## 🏗 **Fitur Utama Aplikasi**

### 🔐 1. Ubah Password (Lebih Aman)
<img width="1034" height="450" alt="image" src="https://github.com/user-attachments/assets/7b90f94f-1717-4c68-93f7-569ae88c2f3b" />
<img width="1022" height="173" alt="image" src="https://github.com/user-attachments/assets/8358701e-f4f3-4995-bbbf-c8346bb4f81d" />

* Validasi username sebelum password boleh diganti
* Menghindari orang lain mengganti password hanya karena tahu username
* Implementasi menggunakan JPA & validasi GUI

---

### 📥 2. Download CSV

- pada data pasien :
<img width="774" height="450" alt="image" src="https://github.com/user-attachments/assets/ba482f3e-a508-477a-824e-e8542e09ca5b" />
<img width="763" height="483" alt="image" src="https://github.com/user-attachments/assets/72a5627f-228e-4cdd-b985-850b284b1738" />

- pada Data Treatment

<img width="779" height="450" alt="image" src="https://github.com/user-attachments/assets/da61ad79-b65a-4edd-b251-750028c478f3" />
<img width="797" height="499" alt="image" src="https://github.com/user-attachments/assets/26890822-6110-405f-9d43-83c6548a9d7d" />
<img width="1088" height="241" alt="image" src="https://github.com/user-attachments/assets/67c426f1-ed70-4f08-87dd-4a970298adb3" />


* Export data pasien/treatment ke file `.csv`
* Memudahkan penyimpanan data offline
* Menggunakan FileWriter di Java

---

### 🧩 3. CRUD (Create, Read, Update, Delete)

Untuk:

* **Data Pasien**

<img width="373" height="300" alt="image" src="https://github.com/user-attachments/assets/9593e408-6fac-4afe-ab20-72265b777623" />

  
* **Data Treatment**

<img width="374" height="300" alt="image" src="https://github.com/user-attachments/assets/27dfe409-5d73-4459-b3fc-ca63226bae11" />


Setiap form dilengkapi dengan:

* Input validation
* Button aksi
* Integrasi JPA

---

### 🪟 4. GUI (Java Swing)

Menggunakan:

<img width="435" height="397" alt="image" src="https://github.com/user-attachments/assets/c39bf0ea-7ed4-4e67-84b7-1fda601ca309" />


* JFrame
* JDialog
* JTextField
* JPasswordField
* JButton

Warna tema 🎨:
☕ *Cream*
🌸 *Mauve Pink*

---

### 🗃 5. Database (PostgreSQL + JPA)

* Mapping entity
* Query menggunakan `EntityManager`
* Persist, merge, remove
* Struktur database dinormalisasi (1NF–3NF)

---

### 📄 6. JasperReport

* Cetak data Pasien
* Cetak data Treatment
* Output berupa file laporan rapi


## ⚙️ **Teknologi yang Digunakan**

| Teknologi       | Deskripsi        |
| --------------- | ---------------- |
| ☕ Java          | Bahasa utama     |
| 🎨 Swing        | GUI              |
| 🗃 JPA          | ORM              |
| 🐘 PostgreSQL   | Database         |
| 📄 JasperReport | Report Generator |

