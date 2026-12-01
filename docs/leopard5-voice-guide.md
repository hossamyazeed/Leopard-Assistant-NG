# Voice command guide — Leopard 5 functions in 1.4.0

**Read this first / اقرأ هذا أولًا**

Every command below needs the head unit running and is spoken from **inside the car** — the microphone is in
the cabin, so no function can be triggered while you are away from the car. Press the steering-wheel
microphone button, then say the command.

كل أمر أدناه يحتاج تشغيل وحدة الشاشة الرئيسية ويُقال من **داخل السيارة** — الميكروفون في المقصورة، لذلك لا يمكن
تشغيل أي وظيفة وأنت بعيد عن السيارة. اضغط زر الميكروفون على عجلة القيادة ثم قل الأمر.

The phrasings are examples, not fixed commands: the assistant understands natural speech in Arabic and
English, so «افتح غطاء الشحن» and "open the charge port cover" both work, and so do other ways of saying it.
Percent values can be spoken in words or digits («إلى النصف»، "to 50 percent").

الأمثلة ليست صيغًا إلزامية: المساعد يفهم الكلام الطبيعي بالعربية والإنجليزية، فتصلح هذه الأمثلة وطرق أخرى
للتعبير. ويمكن قول النسب المئوية بالكلمات أو بالأرقام.

## Sunroof and sunshade / فتحة السقف والستارة

| Say (English) | قل (العربية) | Resolves to |
| --- | --- | --- |
| Open the sunroof | افتح فتحة السقف | `sunroof` · `state` · `open` |
| Close the sunroof | أغلق فتحة السقف | `sunroof` · `state` · `close` |
| Open the sunroof halfway | افتح فتحة السقف إلى النصف | `sunroof` · `openPercent` · `50` |
| Open the sunshade | افتح ستارة السقف | `sunshade` · `state` · `open` |
| Close the sunshade | أغلق ستارة السقف | `sunshade` · `state` · `close` |

## Charge port and trunk / منفذ الشحن والصندوق

| Say (English) | قل (العربية) | Resolves to |
| --- | --- | --- |
| Open the charge port cover | افتح غطاء الشحن | `charging` · `flap` · `open` |
| Close the charge port cover | أغلق غطاء الشحن | `charging` · `flap` · `close` |
| Lock the charging cable | اقفل كابل الشحن | `charging` · `portLock` · `lock` |
| Unlock the charging cable | افتح قفل كابل الشحن | `charging` · `portLock` · `unlock` |
| Set the trunk to open at 80 percent | اضبط الصندوق ليفتح على 80 بالمئة | `trunk` · `height` · `80` |
| Open the trunk | افتح الصندوق | `trunk` · `state` · `open` |

## Wipers / المساحات

| Say (English) | قل (العربية) | Resolves to |
| --- | --- | --- |
| Turn on the wipers | شغّل المساحات | `wiper` · `front` · `on` |
| Turn off the wipers | أطفئ المساحات | `wiper` · `front` · `off` |
| Wash the windscreen | اغسل الزجاج الأمامي | `wiper` · `frontClean` · `clean` |
| Wash the rear window | اغسل الزجاج الخلفي | `wiper` · `rearClean` · `clean` |

## Climate / التكييف

| Say (English) | قل (العربية) | Resolves to |
| --- | --- | --- |
| Max cooling | برّد بأقصى قوة | `ac` · `extremeCool` · `on` |
| Turn off max cooling | أوقف التبريد الأقصى | `ac` · `extremeCool` · `off` |
| Max heating | دفّئ بأقصى قوة | `ac` · `extremeHeat` · `on` |
| Turn off max heating | أوقف التدفئة القصوى | `ac` · `extremeHeat` · `off` |
| Turn on air cleaning | شغّل تنقية الهواء | `ac` · `cleanAir` · `on` |

## Cabin reading lights / أضواء القراءة

| Say (English) | قل (العربية) | Resolves to |
| --- | --- | --- |
| Turn on the front reading light | شغّل ضوء القراءة الأمامي | `cabin` · `frontReading` · `on` |
| Turn on the middle reading light | شغّل ضوء القراءة الأوسط | `cabin` · `middleReading` · `on` |
| Turn on the rear reading light | شغّل ضوء القراءة الخلفي | `cabin` · `rearReading` · `on` |
| Turn off the front reading light | أطفئ ضوء القراءة الأمامي | `cabin` · `frontReading` · `off` |

## Exterior lights and the head-up display / الإضاءة الخارجية والشاشة العلوية

| Say (English) | قل (العربية) | Resolves to |
| --- | --- | --- |
| Turn on the front fog lights | شغّل أضواء الضباب الأمامية | `lights` · `frontFog` · `on` |
| Turn on the rear fog light | شغّل ضوء الضباب الخلفي | `lights` · `rearFog` · `on` |
| Turn on automatic headlights | شغّل الإضاءة التلقائية | `lights` · `auto` · `on` |
| Turn on the unlock welcome lights | شغّل إضاءة الترحيب عند الفتح | `lights` · `unlockWelcome` · `on` |
| Turn off the lock welcome lights | أطفئ إضاءة الترحيب عند القفل | `lights` · `lockWelcome` · `off` |
| Turn on the head-up display | شغّل الشاشة العلوية | `hud` · `state` · `on` |
| Turn off the head-up display | أطفئ الشاشة العلوية | `hud` · `state` · `off` |

> The new controls' value encodings are awaiting the on-car check (see the [roadmap](leopard5-roadmap.md)):
> the assistant reports a refused value as a failed command rather than claiming success.
>
> ترميز قيم العناصر الجديدة في انتظار الفحص على السيارة (انظر [خطة الطريق](leopard5-roadmap.md)):
> يعرض المساعد القيمة المرفوضة كأمر فاشل ولا يدّعي النجاح.
