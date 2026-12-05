# Obrix Cleaner

**Obrix Cleaner**, Android için bir bakım/temizlik uygulamasıdır. Temeli
[SD Maid 2/SE](https://github.com/d4rken-org/sdmaid-se) projesidir (GPLv3, © Matthias Urhahn).
Bu depo, o kodun **değiştirilmiş bir sürümüdür**.

> Bu proje SD Maid geliştiricisiyle bağlantılı değildir, onun tarafından desteklenmez ve
> onun adına dağıtılmaz. "SD Maid" adı, simgesi ve maskotları Matthias Urhahn'a aittir ve
> bu depoda **kullanılmamaktadır**.

## Bu sürümde yapılan değişiklikler

Değişiklik tarihi: **5 Aralık 2026**

1. **"Pro" kilidi kaldırıldı.** Upstream FOSS sürümünde bağış sonrası açılan (ve teknik olarak
   doğrulanmayan) tüm özellikler bu derlemede **her zaman açıktır**:
   `UpgradeRepoFoss.Info.isPro = true`. Önbellek temizleme, kopya silme, medya sıkıştırma,
   zamanlayıcı, sınırsız Swiper, depolama geçmişi ve yedekleme kilitli değildir.
2. **Bağış / "yükselt" akışı kaldırıldı.** GitHub Sponsors ve Buy Me a Coffee bağlantıları
   kaldırıldı; bağlantılar bu deponun adresine yönlendirilir. Reklam, analitik veya izleme
   eklenmedi.
3. **Yeniden markalama + yeni maskot.** Uygulama adı ve tüm varsayılan metinlerde marka adı
   **Obrix Cleaner**. Yeni adaptive icon, monokrom katman ve bildirim ikonu; ayrıca upstream'in
   Lottie maskot animasyonu (`assets/lottie/mascot_animation_coffee_relaxed.json`), sabit kare
   PNG'si, sezonluk şapkaları ve `splash_mascot.png` kaldırıldı; yerine orijinal vektör maskot
   (`obrix_mascot.xml`) geldi. `SdmMascot` composable'ının imzası korundu.
4. **Yeni renk paleti.** Varsayılan tema indigo/turkuaz aralığına taşındı.
4b. **Yeni maskot ve simge.** Orijinal "Brix" vektör maskotu hem uygulama içinde hem de
   launcher adaptive icon'un ön katmanında kullanılır.
4c. **Türkçe arayüz.** `values-tr` kaynakları eklendi: genel eylemler, paneller, ayarlar,
   kurulum ekranları ve derleme bilgisi ekranı çevrildi. Araç içi (SystemCleaner/AppCleaner/…)
   ekranları henüz İngilizce; çevrilmeyen anahtarlar otomatik olarak İngilizceye düşer.
4d. **Rozet ve slogan temizliği.** "FOSS" sürüm rozeti, "Dev" derleme etiketi ve upstream
   sloganları ("Bytes, be gone!" vb.) kaldırıldı; yerine kendi slogan seti geldi.
4e. **Tüm dış bağlantılar bu depoya yönlendirildi.** `sdmse.darken.eu`, Discord daveti ve
   upstream sorun takipçisi yerine depo/release/sorunlar adresleri kullanılır.
5. **Paket kimliği:** `dev.obrix.cleaner` (uygulama kimliği). Dahili Kotlin paket adları
   (`eu.darken.sdmse.*`) GPL kaynağıyla aynı bırakılmıştır.
6. **Lisans kapsamı dışındaki varlıklar çıkarıldı.** Upstream README'sine göre ikon/logo/maskot,
   animasyon ve videolar, dokümantasyon, mağaza metinleri ve **çeviriler** GPLv3 kapsamında
   değildir. Bu nedenle ilgili görseller ve tüm yerel çeviri dosyaları bu depodan çıkarılmıştır.
   Uygulama şu anda yalnızca İngilizce kaynak metinlerle gelir.
7. Sürüm numarası `1.0.0-stable1` olarak ayarlandı; `applicationId` nedeniyle upstream
   uygulamasının üzerine kurulmaz, yanında ayrı bir uygulama olarak durur.

Temizleme motorları (SystemCleaner, AppCleaner, CorpseFinder, Deduplicator, Analyzer, AppControl),
filtre veritabanları, ADB/Shizuku/root erişimi ve AccessibilityService otomasyonu **değiştirilmedi**.

## İndirme

Derlemeler GitHub Actions ile üretilir:

* **Actions** sekmesi → en son "Build APK" çalışması → `obrix-cleaner-apk` artifact'ı
* veya **Releases** sayfasındaki `Obrix-Cleaner.apk`

APK, depodaki `keystore.b64` ile imzalanır (kişisel derleme anahtarı — aşağıdaki uyarıya bakın).

## Kaynaktan derleme

Gereksinimler: JDK 21, Android SDK (platform 36, build-tools 36.0.0).

```bash
export STORE_PATH=/yol/obrix.jks
export STORE_PASSWORD=...
export KEY_ALIAS=obrix
export KEY_PASSWORD=...
./gradlew :app:assembleFossRelease
```

Çıktı: `app/build/outputs/apk/foss/release/*.apk`

## Lisans

Kod **GNU General Public License v3.0** altındadır; `LICENSE` dosyasına bakın.
Orijinal telif: © Matthias Urhahn ve SD Maid 2/SE katkıda bulunanları.
Bu depodaki değişiklikler de aynı lisans altında dağıtılır (GPLv3 §5).

Lisans kapsamı dışında kalan upstream varlıkları (ikonlar, maskotlar, tanıtım görselleri,
animasyonlar, dokümantasyon, mağaza metinleri, çeviriler) bu depoda **bulunmaz**.

## Güvenlik uyarısı (imza anahtarı)

`keystore.b64`, bu derlemeleri imzalamak için depoda **açık** olarak durur. Bu, kişisel/yan
yükleme kullanımı için pratiktir; ancak anahtarı eline geçiren biri `dev.obrix.cleaner`
paketi için güncelleme imzalayabilir. Uygulamayı geniş kitlelere dağıtacaksanız:

1. Kendi anahtarınızı üretin, depodan `keystore.b64` dosyasını kaldırın,
2. anahtarı GitHub Actions **secret** olarak saklayın ve workflow'u ona göre düzenleyin,
3. kullanıcıların eski imzayla gelen kurulumları kaldırıp yeniden kurması gerekeceğini bilin.
