# Lab 01 — Invoice Refactoring

## الفريق: team04

| الاسم الثلاثي | الرقم الجامعي | GitHub | الدور |
| --- | --- | --- | --- |
| [ حنين نادر عواد] | [1721145065] | [https://github.com/hanyn14] | [النسخة القديمة (lab1) + verification.pdf] |
| [معروف سامر الأطرش] | [722168194] | [https://github.com/MaroofAt] | [النسخة الجديدة (lab2)] |
| [علي ابي المصفي  ] | [1722194240] | [https://github.com/AliAlmusfi] | [	README: جدول المسؤوليات وحساب LCOM1 قبل وبعداور] |
[جنا سامر الخطيب ] | [1721145062] | [https://github.com/Janaalkhateb] | [	مخططات UML + GitHub والتسليم] |



## التشغيل
- النسخة القديمة: `s1.lab1.Main` ثم Run As ← Java Application
- النسخة الجديدة: `s1.lab2.Main` ثم Run As ← Java Application

## تحليل النسخة القديمة

| المسؤولية | الدالة | سبب التغيير |
| --- | --- | --- |
| الحساب | `calculateTotal()` | تغيّر نسبة الخصم أو الضريبة أو حدّ الخصم |
| الطباعة | `printInvoice()` | تغيّر شكل الفاتورة |
| الحفظ | `saveToDatabase()` | تغيّر وسيط التخزين أو صيغة السطر المحفوظ |
| الإرسال بالبريد | `sendEmail()` | تغيّر صيغة الرسالة أو آلية الإرسال بالبريد |
| الإرسال بواتساب | `sendwhatsapp()` | تغيّر صيغة الرسالة أو آلية الإرسال بواتساب |

### LCOM1 للصنف القديم `Invoice`
حقول الكائن: `number`, `customerEmail`, `items` (الحقول static والـ constructor والـ getters مستثناة).
الحقول التي تستخدمها كل دالة مباشرةً:

| الدالة | الحقول المستخدمة |
| --- | --- |
| addItem | items |
| calculateTotal | items |
| printInvoice | number, items |
| saveToDatabase | number, customerEmail |
| sendEmail | number, customerEmail |
| sendwhatsapp | number |

الأزواج (6 دوال ← 15 زوجًا):

| الزوج | يشتركان في حقل؟ |
| --- | --- |
| addItem – calculateTotal | نعم (items) |
| addItem – printInvoice | نعم (items) |
| addItem – saveToDatabase | لا |
| addItem – sendEmail | لا |
| addItem – sendwhatsapp | لا |
| calculateTotal – printInvoice | نعم (items) |
| calculateTotal – saveToDatabase | لا |
| calculateTotal – sendEmail | لا |
| calculateTotal – sendwhatsapp | لا |
| printInvoice – saveToDatabase | نعم (number) |
| printInvoice – sendEmail | نعم (number) |
| printInvoice – sendwhatsapp | نعم (number) |
| saveToDatabase – sendEmail | نعم (number, customerEmail) |
| saveToDatabase – sendwhatsapp | نعم (number) |
| sendEmail – sendwhatsapp | نعم (number) |

**LCOM1 = 6** (عدد الأزواج التي لا تشترك في أي حقل).

## التصميم الجديد
- مخطط UML قبل: `docs/uml-before.png`
- مخطط UML بعد: `docs/uml-after.png`

| الصنف | مسؤوليته | LCOM1 |
| --- | --- | --- |
| Invoice | بيانات الفاتورة | 0 |
| InvoiceItem | بيانات البند | لا ينطبق |
| PriceCalculator | الحساب | لا ينطبق |
| InvoiceFormatter | التنسيق | لا ينطبق |
| DatabaseStorage | الحفظ في قاعدة البيانات | 0 |
| FileStorage | الحفظ في الملفات | 0 |
| EmailSender | الإرسال بالبريد | لا ينطبق |
| WhatsAppSender | الإرسال بواتساب | لا ينطبق |
| InvoiceService | تنسيق الخطوات | 3 |

### قبل وبعد
الصنف القديم الوحيد كان LCOM1 = 6 (خمس مسؤوليات في صنف واحد). في التصميم الجديد كل صنف إما بلا حقول كائن (لا ينطبق) أو بدالة واحدة (LCOM1 = 0)، عدا `InvoiceService` وقيمته 3 لأنه منسّق يستخدم اعتماديات مختلفة في كل دالة.

## التحقق
في `docs/verification.pdf` لقطتا مخرجات النسختين جنبًا إلى جنب وعبارة تؤكد تطابقهما.
