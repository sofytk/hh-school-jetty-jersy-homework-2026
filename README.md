Сервер на Spring Boot с 3 эндпоинтами:
- `GET /api/vacancies` — все вакансии
- `GET /api/vacancies/{id}` — одна вакансия
- `POST /api/vacancies` — создание с телом JSON

Фильтр для логирования тела запроса:
- Использует `ContentCachingRequestWrapper`
- Тело не теряется, доходит до контроллера

Тестовые запросы в `requests.http` файле