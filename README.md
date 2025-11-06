# 🧩 **Mayın Tarlası (Java Swing)**

Klasik *Mayın Tarlası* oyununun Java Swing ile geliştirilmiş grafik arayüz versiyonudur. Oyuncu, mayınları açmadan tüm güvenli hücreleri bulmaya çalışır. Oyunda **bayrak hakkı sınırlaması** ve **yanlış bayrak cezası** bulunmaktadır.

---

## 🎮 **Oyun Kuralları**

* Oyun 10x10 boyutunda bir alanda oynanır.
* Toplamda **10 adet mayın** rastgele yerleştirilir.
* Oyuncunun başlangıçta **15 bayrak hakkı** vardır.
* **Sol tıklama:** Hücreyi açar.
* **Sağ tıklama:** Bayrak koyar veya kaldırır.
* **Bayrak kaldırmak bayrak hakkını geri kazandırmaz.**
* Her **3 yanlış bayrakta 2 hak cezası** uygulanır.
* Oyuncu tüm mayınsız hücreleri açarsa kazanır.
* Bir mayına tıklarsa oyun biter.

---

## ⚙️ **Oyun Mekanikleri**

| Durum                         | Etki                    |
| ----------------------------- | ----------------------- |
| Doğru bayrak                  | +1 doğru sayısı artar   |
| Yanlış bayrak                 | +1 yanlış sayısı artar  |
| 3 yanlış bayrak               | −2 hak cezası uygulanır |
| Bayrak kaldırma               | Hak geri verilmez       |
| Mayına tıklama                | Oyun biter              |
| Tüm güvenli hücreler açılırsa | Oyuncu kazanır          |

---

## 🧱 **Kod Yapısı**

### 🛠️ `MayinTarlasi.java`

Ana oyun sınıfıdır. Oyun arayüzünü oluşturur, fare olaylarını dinler ve oyun mantığını yönetir.

**Önemli Metotlar:**

| Metot                        | Açıklama                                               |
| ---------------------------- | ------------------------------------------------------ |
| `generateMine()`             | Rastgele 10 mayın yerleştirir.                         |
| `calculateNumbers()`         | Her hücre için komşu mayın sayısını hesaplar.          |
| `mouseClicked(MouseEvent e)` | Sol ve sağ tıklamaları yönetir.                        |
| `openCell(int row, int col)` | Hücreyi açar, eğer boşsa komşularını da açar.          |
| `showMines()`                | Oyun bittiğinde tüm mayınları gösterir.                |
| `checkWin()`                 | Tüm güvenli hücreler açıldıysa kazanma kontrolü yapar. |
| `updateInfo()`               | Bayrak, doğru bayrak ve kalan hak bilgisini günceller. |
| `resetGame()`                | Yeni oyunu başlatır.                                   |

---

### 🔮 `Btn.java`

`JButton` sınıfından türetilmiş özel bir hücre sınıfıdır. Her hücreye ait konum, mayın durumu ve bayrak bilgilerini tutar.

**Alanlar:**

| Alan    | Tür     | Açıklama               |
| ------- | ------- | ---------------------- |
| `row`   | int     | Satır numarası         |
| `col`   | int     | Sütun numarası         |
| `mine`  | boolean | Hücre mayın mı?        |
| `flag`  | boolean | Hücrede bayrak var mı? |
| `count` | int     | Komşu mayın sayısı     |

---

## 👀 **Oyun Bilgisi Görünümü**

Oyun ekranının üst kısmında aşağıdaki bilgiler anlık olarak gösterilir:

```
Bayraklar: 5 | Doğru bayraklar: 3 | Kalan hak: 8
```

---

## 🔊 **Proje Yapısı**

```
mayinTarlasi/
│
├── Btn.java
├── MayinTarlasi.java
└── resources/
    ├── mine.png
    └── bayrak.png
```

> 🔹 `mine.png` → Mayın görseli (yaklaşık 64×64 px)
> 🔹 `bayrak.png` → Bayrak görseli (yaklaşık 64×64 px)

---

## 🚀 **Çalıştırma**

### 🔧 Komut Satırından:

```bash
javac mayinTarlasi/*.java
java mayinTarlasi.MayinTarlasi
```

### 💻 IDE (Eclipse / IntelliJ / VS Code):

1. `MayinTarlasi.java` dosyasını çalıştır.
2. Oyun penceresi açıldığında oyun otomatik başlar.

---

## 🏁 **Notlar**

* Bayrak hakkı geri verilmediği için oyuncu stratejik davranmalıdır.
* 3 yanlış bayrakta verilen ceza oyunu daha dengeli hale getirir.
* Kod yapısı genelleştirilmiştir, farklı zorluk seviyeleri eklenebilir.

---

## 📜 **Lisans**

Bu proje, eğitim amaçlı hazırlanmıştır. Kodlar serbestçe düzenlenebilir veya genişletilebilir.
