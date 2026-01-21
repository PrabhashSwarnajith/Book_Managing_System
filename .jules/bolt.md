## 2026-01-21 - [Lombok @Data on JPA Entities]
**Learning:** Using `@Data` on JPA entities with relationships (especially self-referencing ones) causes `StackOverflowError` in `hashCode`/`toString` and triggers unnecessary lazy loading of collections, severely impacting performance and stability.
**Action:** Replace `@Data` with `@Getter` and `@Setter` for JPA entities. Use `@ToString.Exclude` if `@ToString` is still needed, or implement manually.
