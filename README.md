# Order Status (DOP)

Лабораторна робота: Data-Oriented Programming у Java — `sealed interface`, `record`,
`switch` з pattern matching та Text Blocks.

## Ієрархія даних

Усі типи публічні, незмінні та знаходяться в пакеті `ua.kpi.comsys.dop`.

```
OrderStatus (sealed interface)
├── Pending
├── Paid(String paymentId, BigDecimal amount)
├── Shipped(String trackingCode, LocalDate dispatchDate)
└── Cancelled(String reason)
```

### Валідація в конструкторах record

| Record | Умова, за якої кидається `IllegalArgumentException` |
|--------|------------------------------------------------------|
| `Paid` | `paymentId` — `null` або порожній/пробільний; `amount` — `null` або `<= 0` |
| `Shipped` | `trackingCode` — `null` або порожній/пробільний; `dispatchDate == null` |
| `Cancelled` | `reason` — `null` або порожній/пробільний |

## Обробник

`OrderProcessor.process(OrderStatus status)`:

- `status == null` → `IllegalArgumentException("Status cannot be null")`;
- `switch` expression з pattern matching без `default` (компілятор перевіряє вичерпність завдяки `sealed`);
- результат формується через Text Blocks.

Приклад результату для `Paid("PAY-123", new BigDecimal("99.99"))`:

```
Order Status: PAID
Details: Payment ID: PAY-123, Amount: $99.99
```

> Text Block завершується переходом на новий рядок, тому результат містить кінцевий `\n`.

## Структура проєкту

```
pom.xml
src/main/java/ua/kpi/comsys/dop/
    OrderStatus.java  Pending.java  Paid.java  Shipped.java  Cancelled.java
    OrderProcessor.java
src/test/java/ua/kpi/comsys/dop/
    OrderProcessorTest.java
```

## Збірка та тести

Потрібні Java 21+ та Maven 3.8+.

```bash
mvn test       # запуск юніт-тестів (JUnit 5)
mvn package    # збірка
```
