## Operating Systems – Peterson Simulation

Bu proje, **İşletim Sistemleri** dersi kapsamında **Peterson Algoritması** kullanılarak
kritik bölge (Critical Section) probleminin Java ile simülasyonunu içermektedir.

## Proje Özellikleri
- Peterson Algoritması ile karşılıklı dışlama (Mutual Exclusion)
- İki thread (Cashier 0 ve Cashier 1) kullanımı
- Ortak paylaşılan kaynak (cashRegister) üzerinde senkronizasyon
- Zaman damgalı (timestamp) konsol çıktıları
- Kritik bölge giriş ve çıkışlarının açık şekilde gösterilmesi

## Kullanılan Yapılar
- Java Thread & Runnable
- Peterson Mutual Exclusion Algorithm
- Critical Section yaklaşımı
- Volatile değişkenler (flag ve turn)

## Çalışma Mantığı
- İki kasiyer thread aynı anda çalışır
- Her thread kritik bölgeye girmeden önce Peterson algoritmasını uygular
- Kritik bölgede kasa bakiyesi artırılır veya azaltılır
- Giriş / çıkış anları ve kasa durumu konsola yazdırılır
- Thread’ler işlemlerini tamamladıktan sonra program sonlanır

## Çıktılar
- Konsol üzerinden zaman damgalı işlem logları
- Her iterasyon için:
  - Önceki kasa bakiyesi
  - Yapılan değişiklik
  - Güncel kasa bakiyesi
- Program sonunda final kasa durumu
