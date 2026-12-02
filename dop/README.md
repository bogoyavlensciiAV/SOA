# Корзина в HTTP-сессии

Запуск: `mvn spring-boot:run` (Java 17+).

`ProductCatalog` — общий Bean с `Map<String, Double>` (название → цена).
`Cart` — Bean с `@SessionScope`: у каждой сессии своя корзина.
`CartItem` содержит только название и количество. Цены и итог используют double.
Клиент должен сохранять и отправлять cookie `JSESSIONID`.

| Метод | URL | Действие |
| --- | --- | --- |
| GET | /api/products | Каталог цен |
| GET | /api/cart | Позиции и общая стоимость |
| POST | /api/cart/items | Добавить количество к существующему |
| PUT | /api/cart/items | Установить новое количество |
| DELETE | /api/cart/items?name=Хлеб | Удалить позицию |
| DELETE | /api/cart | Очистить корзину |

Тело POST и PUT: `{"name":"Хлеб","quantity":2}`.
Количество должно быть положительным целым числом. Неизвестный товар — 404,
недопустимое количество — 400. Изменение отсутствующей позиции — 404.
Повторное удаление допустимо.

Пример в PowerShell:

```powershell
Invoke-RestMethod http://localhost:8080/api/products
$body = @{ name = 'Хлеб'; quantity = 2 } | ConvertTo-Json
Invoke-RestMethod http://localhost:8080/api/cart/items -Method Post -ContentType 'application/json; charset=utf-8' -Body ([System.Text.Encoding]::UTF8.GetBytes($body)) -SessionVariable cartSession
Invoke-RestMethod http://localhost:8080/api/cart -WebSession $cartSession
```
