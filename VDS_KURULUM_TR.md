# League VDS Kurulum

Bu kurulumda VDS sadece araci sunucu olur. Oyuncular birbirine dogrudan dosya gondermez. Hotjoin save dosyasi once VDS'ye gelir, VDS dosya adini ve icerigini kontrol eder, dogruysa oyuncuya aktarir, yanlissa reddeder. VDS save dosyalarini kalici olarak saklamaz.

## Port

Biz oyun portunu sectik: `27890/TCP`.
HWID auth API icin ikinci port: `27891/TCP`.

Baska port vermene gerek yok. Sadece bu iki portu ac. Butun portlari acma, firewall kapatma.

## VDS'ye Atilacak Dosya

VDS tarafinda calisacak Java 23 server jar:

`league-vds-server_java23_v8_20260520.jar`

VDS'de onerilen klasor:

`C:\LeagueVDS`

## Oyunculara Verilecek Oyun Jar

Oyuncularin Age of History 3 klasorune koyup calistiracagi uyumlu VDS client jar:

`test108_restore_steam_multimanager_java23_20260520.jar`

Bu client `146.103.24.224:27890` adresine baglanacak sekilde ayarlandi. SteamMultiManager adi korunarak VDS modunda calisir; lobby, chat, oyun paketleri ve hotjoin save aktarimi VDS uzerinden gider.

## 1. Java Kur

VDS'de Komut Istemi veya PowerShell ac:

```powershell
java -version
```

Java 23 gorunuyorsa tamam. Gorunmuyorsa Java 23 kur.

## 2. Klasor Ac

```powershell
mkdir C:\LeagueVDS
```

`league-vds-server_java23_v8_20260520.jar` dosyasini bu klasore koy.

## 3. Firewall Portunu Ac

PowerShell'i yonetici olarak ac ve sunu calistir:

```powershell
New-NetFirewallRule -DisplayName "League VDS 27890" -Direction Inbound -Action Allow -Protocol TCP -LocalPort 27890
New-NetFirewallRule -DisplayName "League VDS Auth 27891" -Direction Inbound -Action Allow -Protocol TCP -LocalPort 27891
```

Bu sadece `27890` ve `27891` TCP portlarini acar.

## 4. Serveri Calistir

```powershell
cd C:\LeagueVDS
java -jar league-vds-server_java23_v8_20260520.jar --host 0.0.0.0 --port 27890 --auth-port 27891
```

Ekranda buna benzer yazi gelmeli:

```text
League VDS listening on 0.0.0.0:27890
```

Bu pencere acik kaldigi surece VDS server calisir.

## 5. Port Acik mi Test Et

VDS uzerinde:

```powershell
netstat -ano | findstr :27890
```

Kendi bilgisayarinda:

```powershell
Test-NetConnection 146.103.24.224 -Port 27890
```

`TcpTestSucceeded : True` gorursen port disaridan erisiliyor demektir.

## Guvenlik Mantigi

- VDS sadece kendi protokol paketlerini kabul eder.
- Hotjoin save aktariminda sadece bilinen AoH3 save `.json` dosyalari kabul edilir.
- `.zip`, `.exe`, `.bat`, `.cmd`, `.ps1`, klasor yolu, `..`, `/`, `\` gibi path hileleri kabul edilmez.
- Dosya sayisi, chunk sayisi, tek dosya boyutu ve toplam save boyutu limitlidir.
- `Details.json` yoksa hotjoin tamamlanmis sayilmaz.
- VDS save icerigini diske yazmaz; RAM'de kontrol edip hedef oyuncuya aktarir, sonra temizler.
- Loglarda dosya icerigi tutulmaz, sadece lobby/id/durum gibi metadata gorunur.

## Not

VDS server ve client protokolu birlikte guncellendi. Server tarafinda `league-vds-server_java23_v8_20260520.jar`, oyun tarafinda `test108_restore_steam_multimanager_java23_20260520.jar` kullan.
