Everybot 2025 – Command Based Robot
1. Everybot hangi parçalardan oluşur?
Everybot, FRC Kit of Parts kullanılarak yapılabilecek en sade ve işlevsel robottur. Her sezonki oyuna göre güncellenir ve tüm takımlara model/prototip/temel oluşturur. Robonauts(118) tarafından her sezon duyurulur. Temel alt sistemleri şunlardır: ----- Drivebase (şasi, motorlar, tekerlekler)------------------------------------------------------ Robotun sahada hareket etmesini sağlar. Şasi robotun tüm mekanik ve elektronik bileşenlerini taşır, motorlar tekerlekleri döndürerek robotun ileri–geri ve sağ–sol hareketini mümkün kılar. ----- Intake sistemi------------------------------------------------------------------------------- Oyun parçalarını sahadan almayı sağlar. Genellikle dönen roller veya bant mekanizmaları kullanılarak parçalar robotun içine yönlendirilir. Intake, robotun oyuna etkileşime girdiği ilk sistemdir. ----- Manipülatör / Arm (opsiyonel)----------------------------------------------------------------- Alınan oyun parçalarının istenilen konuma taşınmasını ve hedefe bırakılmasını sağlar. Kol (arm) veya kaldırma mekanizması şeklinde olabilir. Her Everybot versiyonunda zorunlu değildir, oyunun gereksinimlerine göre eklenir. ----- Elektronik bileşenler (RoboRIO, motor sürücüler, PDH)------------------------------------------ Robotun beyni ve enerji yönetiminden sorumludur. RoboRIO, yazılan kodu çalıştırarak tüm sistemleri kontrol eder. Motor sürücüler, RoboRIO’dan gelen sinyalleri motorların anlayacağı güce çevirir. PDH ise bataryadan gelen elektriği güvenli şekilde tüm bileşenlere dağıtır.

Her mekanik yapı yazılım tarafında bir subsystem olarak modellenmiştir. Subsystemler robotta bir görevi yerine getiren bölümlerdir, her subsystem robotun çalışması için bir vücuttaki organlar gibi çalışırlar. Hareket, parça alma veya özelleşmiş kolları hareket ettirebilme gibi görevleri yerine getirirler.

2. Neden Command-Based mimari seçildi?
Bu projede Command-Based mimari tercih edilmiştir. Bu mimari:

Modüler bir yapı sağlar

Kodun okunabilirliğini artırır

Yarışma sırasında hızlı müdahale imkânı sunar

WPILib tarafından önerilen standarttır

time based yerine tercih edilmesinde time basedde gördüğüm başlıca eksiler de şunlar; Aynı anda birden fazla sistem çalışıyorsa çakışmalar olası bu yarısma esnasında istenmeyen bi durum Kücük bir değişiklik veya gecmiste yapılan bir hatayı duzeltmek, debugging imkansız çünkü herşey iç içe çok uğraştırıcı ve karmaşık sistemler için cok basit kalıyor Okunabilirliği düşük tek yerde kod duzenine sahip

Tek artısı öğrenmesinin Command Based'e göre daha kolay ve kısa olması

 Shooter Subsystem

Shooter Nedir?
Shooter, FRC robotlarında oyun parçalarını belirli hedeflere fırlatmak için kullanılan sistemdir. Robotun oyun sırasında puan kazanmasına yardımcı olur.
Nasıl Çalışır?
Shooter sisteminde bir motor bulunur. Motor çalıştığında fırlatma mekanizması döner ve oyun parçasını hedefe doğru gönderir.

Kullanım Alanları
- Oyun parçalarını hedefe fırlatmak.
- Robotun puan kazanmasını sağlamak.
- Oyun sırasında hızlı ve kontrollü atış yapmak.

Kod Hakkında
Bu projede Shooter sistemini kontrol etmek için `ShooterSubsystem` sınıfını oluşturduk.

- shoot(): Shooter motorunu çalıştırır.
- stop(): Motoru durdurur.
- shootCommand(): Shooter'ın çalışmasını ve komut bittiğinde durmasını sağlar.

Shooter, Xbox Controller üzerindeki sağ bumper tuşuna basılı tutulduğunda çalışır. Tuş bırakıldığında ise durur.

Kullanılan Teknolojiler
- Java
- WPILib
- REVLib
