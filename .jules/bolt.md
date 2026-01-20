## 2026-01-20 - [JPA Performance Bottleneck: Full Entity Loading]
**Learning:** Loading full JPA entities with `findAll()` when only a DTO is needed is a major performance bottleneck. It causes unnecessary memory consumption, database I/O, and CPU overhead for dirty checking.
**Action:** Use JPA Constructor Projection in the Repository layer to fetch only required fields directly into DTOs. Combined with `@Transactional(readOnly = true)`, it significantly improves read performance.
