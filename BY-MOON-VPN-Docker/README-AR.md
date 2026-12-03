# BY MOON VPN — Docker Android build project

## بناء APK باستخدام Docker

من داخل مجلد المشروع نفّذ:

```bash
docker build -t by-moon-vpn-builder .
docker run --rm -v "$PWD:/workspace" by-moon-vpn-builder
```

بعد نجاح البناء ستجد الملف هنا:

`app/build/outputs/apk/debug/app-debug.apk`

على Windows PowerShell استخدم:

```powershell
docker build -t by-moon-vpn-builder .
docker run --rm -v "${PWD}:/workspace" by-moon-vpn-builder
```

## التكوين المضاف

أُضيف ملف `app/src/main/assets/profile.json` ويحتوي إعداد Trojan/WebSocket/SNI وبيانات HTTP proxy/payload التي أرسلتها، دون تغيير القيم. اسم الملف الشخصي في الواجهة: **عرض يوتيوب**.

## تنبيه مهم حول الاتصال الفعلي

هذا المشروع يجهّز بيئة Docker لبناء APK ويضمّن ملف التكوين داخل التطبيق. لكنه **لا يحتوي حتى الآن على محرك نفق Android فعلي** يقرأ هذا التكوين وينفّذ HTTP CONNECT ثم Trojan + TLS + WebSocket ويمرّر الحزم عبر TUN. لذلك نجاح بناء APK لا يعني أن زر الاتصال سيشغّل VPN؛ التطبيق الحالي سيعرض تنبيهاً بأن المحرك غير مضمّن، ولن يدّعي اتصالاً غير حقيقي.

لا يمكن تحويل ملف Dark Tunnel إلى اتصال فعلي بمجرد تضمينه كـ JSON؛ يجب دمج محرك متوافق واختبار توافق صيغة الـ payload معه. كما أن تضمين بيانات الاتصال داخل APK يجعلها قابلة للاستخراج.

## المتطلبات

- Docker Engine أو Docker Desktop
- اتصال إنترنت أول مرة لتنزيل صورة البناء وأدوات Android SDK
- مساحة قرص كافية لصورة Android SDK

هذا يبني نسخة `debug` غير موقّعة للنشر في المتجر. للتوزيع العام يلزم إعداد توقيع release آمن.
