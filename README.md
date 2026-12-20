# Лаборатори 16 — Эцсийн нэгтгэсэн даалгавар

**Оюутан:** Батбилэг Тэмүүлэн  
**Код:** B232270042  
**Орчин:** Fedora Linux

## 1. Ашигласан хэрэгслүүд

```text
openjdk version "21.0.13.1" 2026-11-17
OpenJDK Runtime Environment (Red_Hat-21.0.13.1.2-1) (build 21.0.13.1+2)
OpenJDK 64-Bit Server VM (Red_Hat-21.0.13.1.2-1) (build 21.0.13.1+2, mixed mode, sharing)
Apache Maven 3.9.11 (Red Hat 3.9.11-5)
Maven home: /usr/share/maven
Java version: 21.0.8, vendor: JetBrains s.r.o., runtime: /home/asaku/android-studio/jbr
Default locale: en_US, platform encoding: UTF-8
OS name: "linux", version: "7.3.6-100.fc43.x86_64", arch: "amd64", family: "unix"
```

JUnit 5, Maven, Checkstyle, JaCoCo, PIT болон GitHub Actions ашиглав.

## 2. Тест дизайн

Кино театрын тасалбарын үнийн спецификацид тулгуурлан
EP болон BVA аргаар тестийн төлөвлөгөө боловсруулав.
Насны ангилал, амралтын өдрийн нэмэгдэл болон
бүлгийн хөнгөлөлтийн нөхцөлийг шалгасан.

Дизайныг тест бичихээс өмнө тусдаа commit хийсэн.

[Тест дизайны хүснэгт](test-design.md)

## 3. Илрүүлсэн алдаанууд

| № | Алдаатай код | Спецификаци | Илрүүлсэн тест | Төрөл |
|---|---|---|---|---|
| 1 | 36-р мөр: `age <= 6` | 6 настай хүүхдийн үнэ 5000 | `basePriceAtBoundaries`: expected 5000, actual 0 | Зааг |
| 2 | 42-р мөр: `age > 65` | 65 наснаас ахмадын үнэ 4000 | `basePriceAtBoundaries`: expected 4000, actual 10000 | Зааг |
| 3 | 55-р мөр: `price / 20` | Амралтын өдөр 20% нэмэгдэнэ | `weekendPrice`: expected 12000, actual 10500 | Тооцоолол |

Эхний хоёр алдаанд нөхцөлийн оператор болон заагийн
утгыг зассан. Гурав дахь алдаанд 5%-ийн оронд
20%-ийн нэмэгдэл тооцдог болгосон.

### Алдаатай тестүүдийн гаралт

```text
org.opentest4j.AssertionFailedError: expected: <12000> but was: <10500>
org.opentest4j.AssertionFailedError: expected: <10200> but was: <8925>
org.opentest4j.AssertionFailedError: expected: <5000> but was: <0>
org.opentest4j.AssertionFailedError: expected: <4000> but was: <10000>
[ERROR]   TicketPricingSpecTest.basePriceAtBoundaries:34 expected: <4000> but was: <10000>
[ERROR]   TicketPricingSpecTest.basePriceAtBoundaries:34 expected: <5000> but was: <0>
[ERROR]   TicketPricingSpecTest.weekendPrice:74 expected: <12000> but was: <10500>
[ERROR]   TicketPricingSpecTest.weekendPrice:74 expected: <10200> but was: <8925>
```

### Засварын дараах үр дүн

```text
[INFO] Tests run: 28, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.143 s -- in mn.edu.must.sqat.TicketPricingSpecTest
[INFO] Tests run: 8, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.010 s -- in mn.edu.must.sqat.TicketPricingTest
[INFO] Tests run: 36, Failures: 0, Errors: 0, Skipped: 0
[INFO] All coverage checks have been met.
[INFO] BUILD SUCCESS
```

- [Анхны тестийн үр дүн](results/mvn-verify-start.txt)
- [Улаан тестийн үр дүн](results/mvn-test-red.txt)
- [Засварын дараах үр дүн](results/mvn-verify-fixed.txt)
- [Засварын дараах хамралт](results/jacoco-fixed.csv)

## 4. Mutation testing

| Үе шат | PIT үр дүн |
|---|---|
| Starter | >> Generated 31 mutations Killed 23 (74%) |
| PR #2 өмнө | >> Generated 31 mutations Killed 31 (100%) |
| PR #2 дараа | >> Generated 31 mutations Killed 31 (100%) |

# Mutation testing

PR #1-д нэмсэн EP/BVA тестүүдээр нөхцөлийн зааг,
үнийн тогтмол утгууд болон тооцооллын өөрчлөлтүүдийг шалгасан.

PR #2 эхлэхэд амьд үлдсэн мутант байгаагүй тул
mutation score-ийг цааш нэмэгдүүлэх боломжгүй байсан.

Гэсэн ч review-ийн дагуу хүүхэд, ахмад болон үнэгүй
тасалбарын нэмэгдэл, хөнгөлөлтийн тооцоог нэмж шалгав.
Мөн finalPrice-ийн хүчингүй нас болон том бүлгийн
нөхцөлийг шалгасан.

Дэлгэрэнгүй хэмжилт:
- [Өмнөх үр дүн](results/pit-before.txt)
- [Дараах үр дүн](results/pit-after.txt)

- [Starter PIT](results/pit-start.txt)
- [Mutation coverage өмнө](results/pit-before.txt)
- [Mutation coverage дараа](results/pit-after.txt)
- [Эцсийн тестийн үр дүн](results/mvn-verify-mutation.txt)

## 5. Git workflow болон CI

Main branch-д шууд өөрчлөлт оруулахыг хориглож,
pull request болон build шалгалтыг шаарддаг болгосон.

Checkstyle нь кодын хэв маягийг, JUnit нь ажиллагааг,
JaCoCo нь мөрийн хамралтын 80%-ийн босгыг шалгасан.

- [PR #1 — тест болон алдааны засвар](https://github.com/Assaaku/lab16-sqat/pull/1)
- [PR #2 — mutation testing](https://github.com/Assaaku/lab16-sqat/pull/2)
- [Direct push татгалзсан гаралт](results/direct-push-rejected.txt)
- [Улаан CI](results/pr1-ci-red.txt)
- [Inline review сэтгэгдлүүд](results/pr1-review.txt)
- [Review checklist](review-checklist.md)

## 6. Дүгнэлт

Энэ лабораториор өмнөх лабуудын тестийн аргуудыг нэг төсөл дээр ашиглаж үзлээ.
EP болон BVA нь насны ангиллын зааг дээр гарсан алдааг илрүүлэхэд тохиромжтой байв.
Starter-ийн найман тест нь ихэвчлэн ангийн дундах утгыг шалгасан тул заагийн алдааг илрүүлээгүй.
Амралтын өдрийн үнийн нэмэгдлийг зөвхөн өссөн эсэхээр шалгах нь бодит хувийг баталгаажуулахгүй байлаа.
Тестийг эхэлж бичсэнээр кодын алдааг засвар хийхээс өмнө баримтжуулах боломжтой болсон.
Кодын өндөр хамралт нь бүх шаардлага зөв хэрэгжсэнийг батлахгүй гэдгийг харсан.
Mutation testing нь тестүүд кодын өөрчлөлтийг хэр сайн илрүүлж байгааг хэмжихэд хэрэгтэй санагдсан.
Review-ийн дараа үнийн тооцооны нэмэлт нөхцөлүүдийг шалгах тест нэмсэн.
Цаашид энэ урсгалыг бодит төслийн өөрчлөлт болон CI/CD процесст ашиглах боломжтой гэж үзэж байна.
