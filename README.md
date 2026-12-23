# سورس دیکامپایل‌شدهٔ اپ رادین AI

> دزدیده شده اپ رادین ai توسط [Sskid](https://github.com/sepehrali1)

سازنده/آپلودکننده: [sepehrali1](https://github.com/sepehrali1)

بازسازی‌شده از فایل `AI.apk` (نسخه ۴.۰) با jadx 1.5.7 روی JRE 17.
کد جاوا حاصل برگردانی از بایت‌کد dex است، نه فایل‌های اصلی کاتلین.

## مشخصات بسته

| فیلد | مقدار |
|---|---|
| package | `com.aistudio.radinbot.kxrvpn` |
| نام اپ | RADIN BOT |
| نسخه | 4.0 (versionCode 4) |
| minSdk / targetSdk | 32 / 37 |
| حجم APK | 73,881,009 بایت (481 ورودی) |
| فایل‌های dex | 7 فایل (`classes.dex` 30MB، `classes3.dex` 12.7MB، `classes6.dex` 10.1MB، `classes4.dex` 9.1MB، `classes5.dex` 7.4MB، `classes7.dex` 0.5MB، `classes2.dex` 44KB) |
| کتابخانهٔ native | ندارد |
| کلاس Application | `com.pairip.application.Application` (لایهٔ لایسنس PairIP) |
| اکتیویتی اصلی | `com.example.MainActivity` |

## ساختار پوشه‌ها

```
AndroidManifest.xml        مانیفست رمزگشایی‌شده
source/com/example/        کد خود اپ — ۱۷۸ فایل جاوا، ۷۰٬۹۷۳ خط
source/...                 کد کتابخانه‌ها (androidx، Compose، Firebase، Room، OkHttp، Kotlin، ...)
resources/res/             منابع رمزگشایی‌شده (values، layout، drawable، font، raw، ...)
resources/assets/          فونت و assetهای اپ
```

### نقشهٔ کد خود اپ (`source/com/example`)

| مسیر | محتوا |
|---|---|
| `viewmodel/RadinViewModel.java` | نگه‌دارندهٔ اصلی وضعیت کل رابط کاربری |
| `data/remote/GeminiEngine.java` | موتور تماس با مدل‌های Gemini |
| `data/remote/RadinCloudRepository.java` | همگام‌سازی با Firestore |
| `data/remote/RadinSubscriptionRepository.java` | اشتراک، کد معرف، پنل ادمین، کانفیگ |
| `data/local/` | Room (entity/dao/database)، `SettingsPreferences`، `RadinSettings` |
| `data/model/` | مدل‌های ابری و محلی، `RadinPersonalitiesKt`، `RadinPersonality` |
| `ui/screens/` | صفحه‌های Compose: Chat، Auth، AdminPanel، Subscription، Settings، Support، Create/Studios، Library/Projects، Personalities، Vision/Enhance/TTS، Voice/Web، Drawer |
| `ui/components/` | `RadinWidgetsKt`، `MarkdownRendererKt`، `PersonalityAvatarKt` |
| `ui/theme/` | رنگ‌ها، تم، تایپوگرافی |
| `util/` | `GoogleAuthHelperKt`، `MediaStorageHelper`، `NotificationHelper`، `ReferralHashUtil`، `TtsController` |

بزرگ‌ترین فایل‌های خود اپ:

| فایل | حجم |
|---|---|
| `ui/screens/ChatScreenKt.java` | ۶۰۵ KB |
| `viewmodel/RadinViewModel.java` | ۳۸۰ KB |
| `ui/screens/AdminPanelScreenKt.java` | ۳۱۲ KB |
| `ui/screens/CreateHubAndStudiosKt.java` | ۳۰۱ KB |
| `ui/screens/SettingsScreensKt.java` | ۲۹۵ KB |
| `ui/components/RadinWidgetsKt.java` | ۲۹۲ KB |
| `ui/screens/LibraryProjectsScreensKt.java` | ۲۶۴ KB |
| `ui/screens/VisionEnhanceTtsScreensKt.java` | ۲۵۶ KB |
| `ui/screens/PersonalitiesScreensKt.java` | ۲۵۶ KB |
| `ui/screens/AuthScreenKt.java` | ۲۰۸ KB |
| `data/remote/RadinSubscriptionRepository.java` | ۲۰۷ KB |
| `ui/screens/RadinDrawerKt.java` | ۱۶۰ KB |

## معماری و عملکرد

- رابط کاربری با Jetpack Compose و تک‌اکتیویتی.
- ذخیرهٔ محلی: Room (`conversations`، `messages`، `memories`، `projects`، `library_items`، شخصیت‌های سفارشی) به‌همراه DataStore/SharedPreferences برای تنظیمات.
- فضای ابری: Firestore با مجموعه‌های `users`، `subscriptions`، `referralCodes`، `serviceLogs`، `systemConfig` و سند کانفیگ `config/radin_settings`؛ زیرمجموعه‌های هر کاربر: `conversations`، `messages`، `memories`، `projects`، `custom_personalities`.
- موتور هوش مصنوعی: `GeminiEngine` از طریق Firebase AI Logic با مدل‌های زیر:
  - `gemini-3.5-flash-lite`
  - `gemini-4-hydrogen`
  - `gemini-3.1-flash-lite-image`
  - `gemini-3-pro-image`
  - `gemini-nano-banana-2.1`
- تایم‌اوت‌های `GeminiEngineKt`: اصلی ۲۵ ثانیه، fallback ۳۵ ثانیه، تصویر ۶۵ ثانیه، deep ۶۰ ثانیه. تلاش مجدد فقط روی 429/503/504 و عبارت‌های گذرا؛ کدهای 400/401/403 غیرگذرا.
- منطق اشتراک و کد معرف در `RadinSubscriptionRepository` (اعتبارسنجی کد حداقل ۴ کاراکتر، بررسی استفادهٔ قبلی، عملیات ادمین).
- تبدیل متن به گفتار با `TtsController`؛ تشخیص گفتار با مجوز `RECORD_AUDIO`.
- مجوزها: INTERNET، ACCESS_NETWORK_STATE، RECORD_AUDIO، POST_NOTIFICATIONS، USE_BIOMETRIC، USE_FINGERPRINT، READ_GSERVICES.

## کانفیگ Firebase (از منابع)

| کلید | مقدار |
|---|---|
| project_id | `gen-lang-client-0286634806` |
| google_app_id | `1:1063331983336:android:bf300cb90d19167fb17e5d` |
| google_api_key | `AIzaSyBVwPJKOmqm8oMey8ufXkGlpCxK9J0RrPM` |
| gcm_defaultSenderId | `1063331983336` |
| storage_bucket | `gen-lang-client-0286634806.firebasestorage.app` |
| firestore_database_id | `ai-studio-android-radinbot-627a9de1-5627-44e8-bd81-7056a1b4a3c6` |
| default_web_client_id | `1063331983336-1je91h3imlmhk9i6rvtdmkb3ils6ab13.apps.googleusercontent.com` |

## نکات دیکامپایل

- jadx روی ۳۸۱ کلاس با خطا تمام کرد (خروجی fallback، عمدتاً در کتابخانه‌ها)؛ همهٔ کلاس‌های `com.example` موجودند.
- سورس اصلی کاتلین در دست نیست: lambdaها، کوروتین‌ها و composableها به شکل `MainActivityKt`، `$1`، `invokeSuspend` و پارامتر `Composer` دیده می‌شوند. خواناست، ولی بدون بازنویسی کامپایل نمی‌شود.
- پروژهٔ Gradle اصلی در APK نیست؛ فایل `build.gradle` و لیست وابستگی‌ها موجود نیست و بازسازی پروژه نیاز به ساختن دوبارهٔ آن از روی importها دارد.

## بازتولید خروجی

```
jadx --no-res -d out AI.apk
jadx --no-src -d out-res AI.apk
```

ابزارها: jadx 1.5.7 — JRE 17 (Temurin).

## فایل‌های مخزن

- `.gitattributes` — پایان خط LF برای همهٔ فایل‌ها، `diff=java` برای جاوا؛ کتابخانه‌ها و منابع با `linguist-vendored` از آمار زبان حذف شده‌اند تا فقط کد خود اپ شمرده شود؛ پسوندهای باینری با `binary` علامت خورده‌اند.
- `.gitignore` — نادیده‌گرفتن فایل‌های IDE، خروجی بیلد و فایل‌های موقت.

## آپلود به گیت‌هاب

ریپوی محلی با شاخهٔ `main` و کامیت اول آماده است؛ فقط ریموت را اضافه و پوش کنید:

```
cd RadinAI-By-Sskid
git remote add origin https://github.com/<user>/<repo>.git
git push -u origin main
```
