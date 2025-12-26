# 1- Java Console RPG: Tepegöz'ün Zindanı

**Slogan:** Stratejik kaynak yönetimi ve sıra tabanlı savaş mekanikleri üzerine kurulu, metin tabanlı bir zindan simülasyonu.

---

# 2- Oyun Hakkında (Overview)

Bu proje, Java programlama dili kullanılarak geliştirilmiş metin tabanlı (Text-Based) bir Rol Yapma Oyunudur (RPG). Oyuncu, dinamik bir ızgara (grid) harita üzerinde bilinmeyen bölgeleri keşfeder, prosedürel olarak karşılaştığı düşmanlarla sıra tabanlı savaşlara girer ve karakterini geliştirerek hayatta kalmaya çalışır. Oyunun temel amacı, sınırlı kaynakları (Can, Mana, Altın) stratejik bir şekilde yöneterek zindanın sonundaki final boss "Tepegöz"ü etkisiz hale getirmektir.

---

# 3- Oyun Türü ve Temel Mekanikler

**Tür:** Text-Based RPG / Dungeon Crawler / Strategy

**Temel Mekanikler:**
* **Sıra Tabanlı Savaş (Turn-Based Combat):** Oyuncu ve yapay zeka (AI) sırayla hamle yapar.
* **Savaş Sisi (Fog of War):** Harita başlangıçta gizlidir (`[--x--]`), oyuncu ilerledikçe bölgeler görünür hale gelir.
* **Ekonomi ve Ticaret:** Savaş ganimetleri ile çalışan dinamik bir market sistemi.
* **Kritik Vuruş ve Kaynak Yönetimi:** Mana havuzunu kullanarak yüksek hasar verme mekaniği.
* **Envanter Yönetimi:** İksir ve ekipmanların kullanımı.

---

# 4- Hikâye / Tema

Oyun, sislerle kaplı karanlık bir zindanda geçer. Oyuncu, bu lanetli bölgeyi temizlemekle görevli isimsiz bir kahramanı kontrol eder. Zindanın derinliklerinde Goblinler ve Kurtlar kol gezmektedir. Zindanın kalbinde ise efsanevi tek gözlü canavar "Tepegöz" yatmaktadır. Atmosfer, her hamlede ekrana yansıyan betimleyici metinler ve savaş logları ile sağlanır. Hikaye, oyuncunun hayatta kalma mücadelesi ve Tepegöz ile olan nihai karşılaşması üzerine kuruludur.

---

# 5- Oynanış (Gameplay)

Oyun döngüsü (Core Loop) şu aşamalardan oluşur:
1.  **Keşif:** Oyuncu haritada hareket eder ve güvenli/tehlikeli bölgeleri açar.
2.  **Karşılaşma:** Belirli koordinatlarda düşmanlarla savaş başlar.
3.  **Savaş:** Oyuncu saldırı, iksir içme veya kaçma kararlarını verir.
4.  **Ödül:** Galibiyet durumunda altın kazanılır ve şansa bağlı (RNG) ganimet düşer.
5.  **Hazırlık:** Kazanılan altınlarla marketten silah/zırh alınır veya can yenilenir.
6.  **İlerleme:** Oyuncu güçlenerek final boss'a ilerler.

---

# 6- Kontroller

Oyun, klavye girdileri üzerinden kontrol edilir. Girdi tamponlama (Input Buffering) hataları minimize edilmiştir.

| Tuş | İşlev |
| :--- | :--- |
| **W, A, S, D** | Harita üzerinde Yukarı, Sol, Aşağı, Sağ yönlerine hareket. |
| **Enter** | Diyalogları geçme ve oyun akışını devam ettirme. |
| **1 - 4** | Savaş ve Market menülerinde seçim yapma. |
| **5** | Menülerden veya oyundan çıkış. |

---

# 7- Ekran Görüntüleri

*Harita Görünümü:*
```text
[--x--] [--x--] [--x--] [--x--] [--x--] [--x--] [--x--] [--x--] [--x--] 
[--x--]   üs     o<--<  [--x--] [--x--] [--x--] [--x--] [--x--] [--x--] 
[--x--] Goblin  [--x--] [--x--] Goblin  [--x--] [--x--] [--x--] [--x--] 
[--x--] [--x--] [--x--] [--x--] [--x--] [--x--] [--x--] [--x--] [--x--] 
[--x--] [--x--] [--x--] [--x--] [--x--] [--x--] [--x--] [--x--] [--x--] 
[--x--] [--x--] [--x--] [--x--]  Kurt   [--x--] [--x--] [--x--] [--x--] 
[--x--] [--x--] [--x--] [--x--] Market  [--x--] [--x--] [--x--] [--x--] 
[--x--] [--x--] [--x--] [--x--] [--x--] [--x--] [--x--] TEPEGÖZ [--x--] 
[--x--] [--x--] [--x--] [--x--] [--x--] [--x--] [--x--] [--x--] [--x--] 

Devam etmek için Enter'a bas...


Lütfen hareket edeceğiniz yönü seçiniz (W,A,S,D):
Devam etmek için Enter'a bas...

```
*Savaş Arayüzü:*
```text
>> Karşına vahşi bir Kurt çıktı!
Devam etmek için Enter'a bas...


İsim: Oyuncu Can: 100/100 | Mana: 100/100
İsim: Goblin Can: 110/110 | Mana: 50/50
İşte senin zamanın!
1-Normal Saldır.
2-Kritik At.
3-Can iksiri iç.
4-Mana iksiri iç.
5-Oyundan Çık.
```
*Market Arayüzü:*
```text

Hoşgeldin Yolcu, Markete hoşgeldin!
Devam etmek için Enter'a bas...

O 100cık altınla ne alacaksın bakalım?
1- Can iksiri - 50 Altın
2- Mana iksiri - 100 Altın
3- Kılıç - 250 Altın
4- Çelik Yelek - 250 Altın
5- Çıkış

```


# 8- Kurulum (Installation)
Oyunu oynamak için herhangi bir kod editörüne ihtiyacınız yoktur.

1. Releases kısmından oyunun son sürümü olan Tepegoz_Zindani.exe dosyasını indirin.

2. İndirdiğiniz .exe dosyasına çift tıklayın.

3. Oyun penceresi açılacak ve macera başlayacaktır!

**(Not: Windows Defender veya Antivirüs programınız bilinmeyen bir yayıncı olduğu için uyarı verebilir, "Yine de çalıştır" diyerek devam edebilirsiniz.)**

# 9- Gereksinimler
**İşletim Sistemi:** Windows 10 veya 11.

**Yazılım:** Bilgisayarınızda Java (JRE) yüklü olması önerilir (Eğer .exe içerisine Java gömülmediyse).

# 10- Kullanılan Teknolojiler
**Programlama Dili:** Java (Standard Edition)

**Paradigma:** Nesne Yönelimli Programlama (OOP)

**Kütüphaneler:**

* java.util.Scanner: Kullanıcı girdilerini işlemek için.

* java.util.Random: Savaş ve ganimet sistemindeki olasılık hesaplamaları için.

* java.util.InputMismatchException: Hata yönetimi için.

# 11- Proje Yapısı (Dosya Dizini)
Proje, "Separation of Concerns" (İlgi Alanlarının Ayrımı) prensibine göre modülerize edilmiştir:

**Main.java:** Uygulamanın giriş noktası (Entry Point).

**GameController.java:** Oyun döngüsünü, menüleri ve akış kontrolünü yöneten ana sınıf.

**Dungeon.java:** 2D matris harita yapısını, koordinat sistemini ve hafıza mantığını yönetir.

**Entity.java (Abstract):** Player ve Enemy sınıfları için temel özellikleri (Can, Mana, Hasar) barındıran soyut sınıf.

**Player.java:** Oyuncu aksiyonları ve Backpack (Inner Class) yapısı.

**Enemy.java:** Düşman özellikleri ve yapay zeka mantığı.

**Item.java (Abstract):** Eşya hiyerarşisi için soyut sınıf.

**Weapon.java & Armor.java:** Saldırı ve savunma eşyaları.

**ICombat.java (Interface):** Savaş yeteneklerini standartlaştıran arayüz.

# 12- Geliştirme Süreci
Proje geliştirilirken "Sıfırdan Mimari Kurma" yaklaşımı benimsenmiştir.

**Analiz:** İhtiyaç duyulan sınıflar (Entity, Map) belirlendi.

**Prototipleme:** Temel hareket mekaniği ve harita çizimi kodlandı.

**Sorun Çözümü:** Konsol oyunlarında sık yaşanan Scanner atlama sorunu (Input Buffering), özel bir cleanInputBuffer metodu ile çözüldü.

**Refactoring:** Kod tekrarını önlemek için kalıtım (Inheritance) ve arayüzler (Interfaces) sisteme entegre edildi. Harita hafızası için koordinat kontrol sistemi eklendi.

# 13- Bilinen Sorunlar (Known Issues)
**Konsol Temizleme:** Java konsol uygulamalarında standart bir "ekran temizleme" (clear screen) komutu işletim sistemine göre değiştiği için, ekran temizliği "yeni satır yazdırma" yöntemiyle simüle edilmiştir.

**Karakter Kodlaması:** Bazı eski terminallerde Türkçe karakterler (ş, ı, ğ) düzgün görüntülenmeyebilir.

# 14- Gelecek Planları (Roadmap)
Projenin ilerleyen sürümleri için planlanan özellikler:

**[ ] Kayıt Sistemi (Save/Load):** Oyuncu verilerinin .json veya .txt dosyasına kaydedilmesi.

**[ ] Rastgele Harita Oluşturma (Procedural Generation):** Her oyunda farklı bir zindan yapısı.

**[ ] Karakter Sınıfları:** Savaşçı, Büyücü ve Okçu gibi farklı başlangıç sınıfları.

**[ ] ASCII Art:** Görsel zenginlik için karakter tabanlı grafikler.

# 15- Katkıda Bulunma
Bu açık kaynaklı bir eğitim projesidir. Katkıda bulunmak isterseniz:

* Projeyi Fork'layın.

* Yeni bir özellik için dal (Branch) oluşturun (git checkout -b yeni-ozellik).

* Değişikliklerinizi Commit'leyin.

* Ana dala (Main Branch) bir Pull Request gönderin.

# 16- Lisans
Bu proje **MIT Lisansı** ile lisanslanmıştır. Kodlar eğitim ve geliştirme amaçlı özgürce kullanılabilir.

# 17- İletişim
**Geliştirici:** Ege Efe Korkmaz **GitHub:** https://github.com/EGF09 **E-posta:** efege0906@gmail.com