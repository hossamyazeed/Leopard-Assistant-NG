# New Leopard 5 functions in version 1.4.0

## English

Version 1.4.0 adds these functions to the Leopard 5 fork. All of them are spoken commands — see the
[voice command guide](leopard5-voice-guide.md) for example phrasing in Arabic and English. Every command
needs the head unit running and is spoken from **inside** the car: the microphone is in the cabin.

### Sunroof and sunshade (fixed in 1.4.0-beta.2)

- **Sunroof** — "open the sunroof", "close the sunroof", or a percent: 0 is closed, 100 is fully open.
  This car refuses the sunroof's own open/close command, so the assistant drives the percentage control
  instead, which the car accepts.
- **Sunshade** — "open the sunshade", "close the sunshade", or a percent (0 closed, 100 open).

### Charge port — new family `charging`

- **Charge port cover** — open or close the cover over the charging socket.
- **Charge port lock** — lock or unlock the charging cable's lock.

### Trunk opening height

- **Trunk opening height** — set how high the power tailgate opens, as a percent (0 = lowest,
  100 = the fully open height the car was taught). The trunk lid itself is still opened and closed as before.

### Wipers — new family `wiper`

- **Front wipers** — on or off.
- **Windscreen wash** — spray and wipe once.
- **Rear window wash** — spray and wipe once.

### Climate presets

- **Extreme cooling** — the car's maximum-cooling preset, on or off.
- **Extreme heating** — the car's maximum-heating preset, on or off.
- **Air cleaning** — automatic cabin air cleaning, on or off.

### Cabin reading lights

- **Front, middle and rear reading lights** — each on or off, beside the existing cabin ceiling light.

### Exterior lights — new family `lights`

- **Front fog lights** and **rear fog light** — on or off.
- **Automatic headlights** — on or off.
- **Welcome lights when locking**, **welcome lights when unlocking** — the two switches the car
  shows when you lock or unlock it; set them from the driver's seat.

### Head-up display — new family `hud`

- **Head-up display** — on or off.

> Note: the words each new function understands are listed above; the exact numbers the app sends to the
> car for a few of the new controls are best guesses until the on-car check (see the
> [roadmap](leopard5-roadmap.md)). A wrong value is reported as a failed command, not silently kept.

---

## العربية

يضيف الإصدار 1.4.0 الوظائف التالية إلى نسخة سيارة Leopard 5. كلها أوامر صوتية — راجع
[دليل الأوامر الصوتية](leopard5-voice-guide.md) لأمثلة بالعربية والإنجليزية. كل أمر يحتاج تشغيل وحدة الشاشة
الرئيسية ويُقال من **داخل السيارة**: الميكروفون في المقصورة.

### فتحة السقف والستارة (أُصلحتا في 1.4.0-beta.2)

- **فتحة السقف** — «افتح فتحة السقف»، «أغلق فتحة السقف»، أو بنسبة مئوية: 0 مغلقة، 100 مفتوحة تمامًا.
  هذه السيارة ترفض أمر الفتح/الإغلاق الخاص بفتحة السقف، لذلك يقود المساعد عنصر التحكم بالنسبة المئوية
  الذي تقبله السيارة.
- **ستارة السقف** — «افتح الستارة»، «أغلق الستارة»، أو بنسبة مئوية (0 مغلقة، 100 مفتوحة).

### منفذ الشحن — عائلة جديدة `charging`

- **غطاء منفذ الشحن** — فتح أو إغلاق الغطاء فوق مقبس الشحن.
- **قفل منفذ الشحن** — قفل أو فتح قفل كابل الشحن.

### ارتفاع فتح الصندوق

- **ارتفاع فتح الصندوق** — ضبط مدى ارتفاع باب الصندوق الكهربائي بنسبة مئوية (0 = الأدنى،
  100 = الارتفاع المفتوح تمامًا الذي تعلّمته السيارة). فتح الصندوق وإغلاقه كما هو معتاد.

### المساحات — عائلة جديدة `wiper`

- **المساحات الأمامية** — تشغيل أو إيقاف.
- **غسل الزجاج الأمامي** — رش ومسح مرة واحدة.
- **غسل الزجاج الخلفي** — رش ومسح مرة واحدة.

### إعدادات التكييف

- **تبريد أقصى** — إعداد التبريد الأقصى في السيارة، تشغيل أو إيقاف.
- **تدفئة قصوى** — إعداد التدفئة القصوى في السيارة، تشغيل أو إيقاف.
- **تنقية الهواء** — تنقية هواء المقصورة التلقائية، تشغيل أو إيقاف.

### أضواء القراءة في المقصورة

- **أضواء القراءة الأمامي والأوسط والخلفي** — كلمّا منها تشغيل أو إيقاف، إلى جانب إضاءة سقف المقصورة.

### الإضاءة الخارجية — عائلة جديدة `lights`

- **أضواء الضباب الأمامية** و**ضوء الضباب الخلفي** — تشغيل أو إيقاف.
- **الإضاءة التلقائية** — تشغيل أو إيقاف.
- **إضاءة الترحيب عند القفل** و**إضاءة الترحيب عند الفتح** — المفتاحان اللذان تعرضهما السيارة عند
  القفل والفتح؛ اضبطهما من مقعد القيادة.

### الشاشة العلوية HUD — عائلة جديدة `hud`

- **الشاشة العلوية** — تشغيل أو إيقاف.

> ملاحظة: الكلمات التي تفهمها كل وظيفة جديدة مذكورة أعلاه؛ والأرقام الدقيقة التي يرسلها التطبيق إلى
> السيارة لبعض العناصر الجديدة تقديرات مبدئية حتى الفحص على السيارة (انظر
> [خطة الطريق](leopard5-roadmap.md)). القيمة الخاطئة تُبلَّغ كأمر فاشل ولا تُترك بصمت.
